package com.bvps.service.impl;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bvps.model.BaiKiemTra;
import com.bvps.model.DapAn;
import com.bvps.model.KetQuaChiTiet;
import com.bvps.model.KetQuaLamBai;
import com.bvps.model.NguoiDung;
import com.bvps.repository.KetQuaChiTietRepository;
import com.bvps.repository.KetQuaLamBaiRepository;
import com.bvps.service.BaiKiemTraService;
import com.bvps.service.CauHoiService;
import com.bvps.service.KetQuaLamBaiService;
import com.bvps.service.NguoiDungService;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class KetQuaLamBaiServiceImpl implements KetQuaLamBaiService {

	@Autowired
	private KetQuaLamBaiRepository ketQuaLamBaiRepository;

	@Autowired
	private KetQuaChiTietRepository ketQuaChiTietRepository;

	@Autowired
	private BaiKiemTraService baiKiemTraService;

	@Autowired
	private NguoiDungService nguoiDungService;

	@Autowired
	private CauHoiService cauHoiService;
	
	@Override
	public List<KetQuaLamBai> findAll() {
		return ketQuaLamBaiRepository.findAll();
	}

	@Override
	public KetQuaLamBai findById(Integer id) {
		return ketQuaLamBaiRepository.findById(id)
				.orElseThrow(() -> new EntityNotFoundException("Không tìm thấy kết quả với id: " + id));
	}

	@Override
	@Transactional
	public KetQuaLamBai batDauLamBai(Integer baiKiemTraId, Integer nguoiDungId) {
		if (ketQuaLamBaiRepository.existsByNguoiDung_IdAndBaiKiemTra_Id(nguoiDungId, baiKiemTraId)) {
			throw new IllegalStateException("Người dùng đã làm bài kiểm tra này rồi");
		}

		BaiKiemTra baiKiemTra = baiKiemTraService.findById(baiKiemTraId);
		NguoiDung nguoiDung = nguoiDungService.findById(nguoiDungId);

		KetQuaLamBai ketQua = new KetQuaLamBai();
//        // 1. Tạo phiếu làm bài
//        KetQuaLamBai ketQua = KetQuaLamBai.builder()
//            .baiKiemTra(baiKiemTra)
//            .nguoiDung(nguoiDung)
//            .thoiGianBat(LocalDateTime.now())
//            .trangThai(0)
//            .build();
		KetQuaLamBai savedKetQua = ketQuaLamBaiRepository.save(ketQua);
// 
//        // 2. Tạo sẵn dòng trả lời rỗng cho từng câu hỏi
//        List<CauHoi> danhSachCauHoi = cauHoiService.findByBaiKiemTraId(baiKiemTraId);
//        List<KetQuaChiTiet> chiTiets = danhSachCauHoi.stream()
//            .map(cauHoi -> KetQuaChiTiet.builder()
//                .ketQua(savedKetQua)
//                .cauHoi(cauHoi)
//                .dapAnChon(null)
//                .laDung(null)
//                .build())
//            .toList();
//        ketQuaChiTietRepository.saveAll(chiTiets);

		return savedKetQua;
	}

	@Override
	@Transactional
	public void traLoi(Integer ketQuaId, Integer cauHoiId, Integer dapAnChonId) {
		KetQuaLamBai ketQua = findById(ketQuaId);
		if (ketQua.getTrangThai() != 0) {
			throw new IllegalStateException("Bài đã nộp, không thể chỉnh sửa đáp án");
		}

		KetQuaChiTiet chiTiet = ketQuaChiTietRepository.findByKetQua_IdAndCauHoi_Id(ketQuaId, cauHoiId).orElseThrow(
				() -> new EntityNotFoundException("Không tìm thấy câu hỏi " + cauHoiId + " trong bài làm " + ketQuaId));

		if (dapAnChonId != null) {
			DapAn dapAn = new DapAn();
			dapAn.setId(dapAnChonId);
			chiTiet.setDapAnChon(dapAn);
		} else {
			chiTiet.setDapAnChon(null); // bỏ qua câu hỏi
		}
		ketQuaChiTietRepository.save(chiTiet);
	}

	@Override
	@Transactional
	public KetQuaLamBai nopBai(Integer ketQuaId) {
		KetQuaLamBai ketQua = findById(ketQuaId);
		if (ketQua.getTrangThai() != 0) {
			throw new IllegalStateException("Bài đã được nộp trước đó");
		}

		// 1. Chấm từng câu: so sánh dapAnChon với dapAnDung của câu hỏi
		List<KetQuaChiTiet> chiTiets = ketQuaChiTietRepository.findByKetQua_Id(ketQuaId);
		for (KetQuaChiTiet ct : chiTiets) {
			if (ct.getDapAnChon() == null) {
				ct.setLaDung(false); // bỏ qua = sai
			} else {
				Integer dapAnChonId = ct.getDapAnChon().getId();
				Integer dapAnDungId = ct.getCauHoi().getDapAnDung() != null ? ct.getCauHoi().getDapAnDung().getId()
						: null;
				ct.setLaDung(dapAnChonId.equals(dapAnDungId));
			}
		}
		ketQuaChiTietRepository.saveAll(chiTiets);

		// 2. Tính tổng điểm = số câu đúng
		long tongDiem = chiTiets.stream().filter(ct -> Boolean.TRUE.equals(ct.getLaDung())).count();

		// 3. Cập nhật phiếu làm bài
		ketQua.setTongDiem((int) tongDiem);
		ketQua.setThoiGianNop(LocalDateTime.now());
		ketQua.setTrangThai(2); // đã chấm
		return ketQuaLamBaiRepository.save(ketQua);
	}

	@Override
	public List<KetQuaLamBai> findByNguoiDungId(Integer nguoiDungId) {
		return ketQuaLamBaiRepository.findByNguoiDung_Id(nguoiDungId);
	}

	@Override
	public List<KetQuaLamBai> findByBaiKiemTraId(Integer baiKiemTraId) {
		return ketQuaLamBaiRepository.findByBaiKiemTra_Id(baiKiemTraId);
	}

	@Override
	public List<KetQuaLamBai> getBangDiem(Integer baiKiemTraId) {
		return ketQuaLamBaiRepository.findBangDiemByBaiKiemTraId(baiKiemTraId);
	}

	@Override
	public Double getAvgDiem(Integer baiKiemTraId) {
		return ketQuaLamBaiRepository.avgDiemByBaiKiemTraId(baiKiemTraId);
	}
}