package com.bvps.service.impl;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bvps.model.BaiKiemTra;
import com.bvps.model.CauHoi;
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

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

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

		// 1. Kiểm tra người dùng đã có kết quả cho bài này chưa
		Optional<KetQuaLamBai> ketQuaOpt = ketQuaLamBaiRepository.findByNguoiDung_IdAndBaiKiemTra_Id(nguoiDungId,
				baiKiemTraId);

		// 2. Nếu đã có kết quả
		if (ketQuaOpt.isPresent()) {

			KetQuaLamBai ketQua = ketQuaOpt.get();

			if (ketQua.getTrangThai() == 0) {

				// Người dùng đã bắt đầu trước đó
				// nhưng thoát khỏi trang
				// => trả lại phiên cũ

				return ketQua;
			}

			// ĐÃ NỘP
			if (ketQua.getTrangThai() == 1) {

				throw new IllegalStateException("Bạn đã nộp bài kiểm tra này rồi!");
			}
		}

		// 3. Lấy bài kiểm tra
		BaiKiemTra baiKiemTra = baiKiemTraService.findById(baiKiemTraId);

		if (baiKiemTra == null) {
			throw new IllegalArgumentException("Không tìm thấy bài kiểm tra!");
		}

		// 4. Lấy người dùng
		NguoiDung nguoiDung = nguoiDungService.findById(nguoiDungId);

		if (nguoiDung == null) {
			throw new IllegalArgumentException("Không tìm thấy người dùng!");
		}

		// 5. Tạo phiên làm bài mới
		KetQuaLamBai ketQua = KetQuaLamBai.builder().baiKiemTra(baiKiemTra).nguoiDung(nguoiDung)
				.thoiGianBat(LocalDateTime.now()).trangThai(0).thoiGianConLai(baiKiemTra.getThoiGianLamBai() * 60) // ĐANG
																													// LÀM
				.build();

		KetQuaLamBai savedKetQua = ketQuaLamBaiRepository.save(ketQua);

		// 6. Lấy danh sách câu hỏi
		List<CauHoi> danhSachCauHoi = cauHoiService.findByBaiKiemTraId(baiKiemTraId);

		// 7. Tạo các dòng kết quả chi tiết
		List<KetQuaChiTiet> chiTiets = danhSachCauHoi.stream().map(cauHoi -> KetQuaChiTiet.builder().ketQua(savedKetQua)
				.cauHoi(cauHoi).dapAnChon(null).laDung(null).build()).toList();

		ketQuaChiTietRepository.saveAll(chiTiets);

		return savedKetQua;
	}

	@Override
	@Transactional(readOnly = true)
	public KetQuaLamBai findBaiDangLam(Integer baiKiemTraId, Integer nguoiDungId) {

		return ketQuaLamBaiRepository.findByNguoiDung_IdAndBaiKiemTra_IdAndTrangThai(nguoiDungId, baiKiemTraId, 0)
				.orElse(null);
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
		long tongCauDung = chiTiets.stream().filter(ct -> Boolean.TRUE.equals(ct.getLaDung())).count();
		long tongDiem = tongCauDung / ketQua.getTongSoCauHoi() * 100;

		LocalDateTime thoiGianHienTai = LocalDateTime.now();

		int soGiay = (int) Duration.between(ketQua.getThoiGianBat(), thoiGianHienTai).getSeconds();

		System.out.println(soGiay + ": giây");

		int timeLeft = ketQua.getBaiKiemTra().getThoiGianLamBai() * 60 - soGiay;

		System.out.println(timeLeft + ": Thời gian còn lại");

		// 3. Cập nhật phiếu làm bài
		ketQua.setTongDiem((int) tongDiem);
		ketQua.setThoiGianNop(LocalDateTime.now());
		ketQua.setTrangThai(1); // đã chấm

		if (timeLeft < 0) {
			ketQua.setTrangThai(3);
			ketQua.setTongDiem(0);
		}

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

	@Override
	public Integer soLuongCauDaLam(Integer ketQuaId) {
		// TODO Auto-generated method stub
		return ketQuaChiTietRepository.soLuongCauLam(ketQuaId);
	}

	@Override
	public List<KetQuaLamBai> findByKhoaPhongId(String khoaPhongId) {
		return ketQuaLamBaiRepository.findByKhoaPhongId(khoaPhongId);
	}

	@Override
	public KetQuaLamBai duyet(Integer id) {
		KetQuaLamBai ketQuaLamBai = findById(id);
		ketQuaLamBai.setTrangThai(2);

		return ketQuaLamBaiRepository.save(ketQuaLamBai);
	}

	@Override
	public KetQuaLamBai chinhSuaDiem(Integer id, Integer diemMoi) {
		KetQuaLamBai ketQuaLamBai = findById(id);
		ketQuaLamBai.setTongDiem(diemMoi);

		return ketQuaLamBaiRepository.save(ketQuaLamBai);
	}

	@Override
	public KetQuaLamBai tuChoi(Integer id) {
		KetQuaLamBai ketQuaLamBai = findById(id);
		ketQuaLamBai.setTrangThai(3);
		ketQuaLamBai.setTongDiem(0);

		return ketQuaLamBaiRepository.save(ketQuaLamBai);
	}

	@Override
	public KetQuaLamBai moLai(Integer id) {
		KetQuaLamBai ketQuaLamBai = findById(id);
		ketQuaLamBai.setTrangThai(1);

		return ketQuaLamBaiRepository.save(ketQuaLamBai);
	}

	@Override
	public KetQuaLamBai luuThoiGian(Integer id, Integer timeLeft) {
		KetQuaLamBai ketQuaLamBai = findById(id);
		ketQuaLamBai.setThoiGianConLai(timeLeft);

		return ketQuaLamBaiRepository.save(ketQuaLamBai);
	}

}