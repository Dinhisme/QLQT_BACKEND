package com.bvps.service.impl;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bvps.model.BaiKiemTra;
import com.bvps.model.BaiKiemTraKhoaPhong;
import com.bvps.model.BaiKiemTraQuyTrinh;
import com.bvps.model.KhoaPhong;
import com.bvps.model.QuyTrinh;
import com.bvps.repository.BaiKiemTraKhoaPhongRepository;
import com.bvps.repository.BaiKiemTraQuyTrinhRepository;
import com.bvps.repository.BaiKiemTraRepository;
import com.bvps.repository.KetQuaLamBaiRepository;
import com.bvps.service.BaiKiemTraService;
import com.bvps.service.KhoaPhongService;
import com.bvps.service.QuyTrinhService;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BaiKiemTraServiceImpl implements BaiKiemTraService {

	@Autowired
	private BaiKiemTraRepository baiKiemTraRepository;

	@Autowired
	private BaiKiemTraQuyTrinhRepository baiKiemTraQuyTrinhRepository;

	@Autowired
	private BaiKiemTraKhoaPhongRepository baiKiemTraKhoaPhongRepository;

	@Autowired
	private QuyTrinhService quyTrinhService;

	@Autowired
	private KhoaPhongService khoaPhongService;

	@Autowired
	private KetQuaLamBaiRepository ketQuaLamBaiRepository;

	@Override
	public List<BaiKiemTra> findAll() {
		return baiKiemTraRepository.findAll();
	}

	@Override
	public BaiKiemTra findById(Integer id) {
		return baiKiemTraRepository.findById(id)
				.orElseThrow(() -> new EntityNotFoundException("Không tìm thấy bài kiểm tra với id: " + id));
	}

	@Override
	@Transactional
	public BaiKiemTra saveWithQuyTrinhAndKhoaPhong(BaiKiemTra baiKiemTra, List<Integer> quyTrinhIds,
			List<String> khoaPhongIds) {
		// Tận dụng cascade = CascadeType.ALL:
		// chỉ cần set list BaiKiemTraQuyTrinh vào BaiKiemTra rồi save 1 lần là xong
		if (quyTrinhIds != null && !quyTrinhIds.isEmpty()) {
			List<BaiKiemTraQuyTrinh> lienKets = new ArrayList<>();
			for (int i = 0; i < quyTrinhIds.size(); i++) {
				QuyTrinh quyTrinh = quyTrinhService.findById(quyTrinhIds.get(i));
				BaiKiemTraQuyTrinh lienKet = new BaiKiemTraQuyTrinh();
				lienKet.setBaiKiemTra(baiKiemTra);
				lienKet.setQuyTrinh(quyTrinh);
				lienKet.setThuTu(i + 1);
				lienKets.add(lienKet);
			}
			baiKiemTra.setBaiKiemTraQuyTrinhs(lienKets);
		}

		if (khoaPhongIds != null && !khoaPhongIds.isEmpty()) {
			List<BaiKiemTraKhoaPhong> lienKets = new ArrayList<>();
			for (int i = 0; i < khoaPhongIds.size(); i++) {
				KhoaPhong khoaPhong = khoaPhongService.findById(khoaPhongIds.get(i));
				BaiKiemTraKhoaPhong lienKet = new BaiKiemTraKhoaPhong();
				lienKet.setBaiKiemTra(baiKiemTra);
				lienKet.setKhoaPhong(khoaPhong);
				lienKets.add(lienKet);
			}
			baiKiemTra.setBaiKiemTraKhoaPhongs(lienKets);
		}

		// 1 lần save duy nhất — cascade tự lưu BaiKiemTraQuyTrinh
		return baiKiemTraRepository.save(baiKiemTra);
	}

	@Override
	@Transactional
	public BaiKiemTra updateWithQuyTrinhAndKhoaPhong(BaiKiemTra baiKiemTra, List<Integer> quyTrinhIds,
			List<String> khoaPhongIds) {

		Integer baiKiemTraId = baiKiemTra.getId();

		// XÓA QUY TRÌNH CŨ
		baiKiemTraQuyTrinhRepository.deleteByBaiKiemTraId(baiKiemTraId);

		// XÓA KHOA PHÒNG CŨ
		baiKiemTraKhoaPhongRepository.deleteByBaiKiemTraId(baiKiemTraId);

		// THÊM QUY TRÌNH MỚI
		List<BaiKiemTraQuyTrinh> lienKetQuyTrinhs = new ArrayList<>();

		if (quyTrinhIds != null && !quyTrinhIds.isEmpty()) {

			for (int i = 0; i < quyTrinhIds.size(); i++) {

				Integer quyTrinhId = quyTrinhIds.get(i);

				QuyTrinh quyTrinh = quyTrinhService.findById(quyTrinhId);

				if (quyTrinh == null) {
					continue;
				}

				BaiKiemTraQuyTrinh lienKet = new BaiKiemTraQuyTrinh();

				lienKet.setBaiKiemTra(baiKiemTra);
				lienKet.setQuyTrinh(quyTrinh);
				lienKet.setThuTu(i + 1);

				lienKetQuyTrinhs.add(lienKet);
			}
		}

		baiKiemTra.setBaiKiemTraQuyTrinhs(lienKetQuyTrinhs);

		// THÊM KHOA PHÒNG MỚI
		List<BaiKiemTraKhoaPhong> lienKetKhoaPhongs = new ArrayList<>();

		if (khoaPhongIds != null && !khoaPhongIds.isEmpty()) {

			for (String khoaPhongId : khoaPhongIds) {

				KhoaPhong khoaPhong = khoaPhongService.findById(khoaPhongId);

				if (khoaPhong == null) {
					continue;
				}

				BaiKiemTraKhoaPhong lienKet = new BaiKiemTraKhoaPhong();

				lienKet.setBaiKiemTra(baiKiemTra);
				lienKet.setKhoaPhong(khoaPhong);

				lienKetKhoaPhongs.add(lienKet);
			}
		}

		baiKiemTra.setBaiKiemTraKhoaPhongs(lienKetKhoaPhongs);

		return baiKiemTraRepository.save(baiKiemTra);
	}

	@Override
	@Transactional
	public void delete(Integer id) {

		BaiKiemTra baiKiemTra = baiKiemTraRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Không tìm thấy bài kiểm tra!"));

		// Kiểm tra đã có người làm bài chưa
		boolean daCoKetQua = ketQuaLamBaiRepository.existsByBaiKiemTra_Id(id);

		if (daCoKetQua) {
			throw new IllegalStateException("Bài kiểm tra đã có người tham gia, không thể xóa!");
		}

		// Nếu chưa có kết quả thì mới xóa
		baiKiemTraRepository.delete(baiKiemTra);
	}

	@Override
	public List<BaiKiemTra> findByTrangThai(Integer trangThai) {
		return baiKiemTraRepository.findByTrangThai(trangThai);
	}

	@Override
	public List<BaiKiemTra> findByTen(String ten) {
		return baiKiemTraRepository.findByTenBaiKiemContainingIgnoreCase(ten);
	}

	@Override
	@Transactional
	public void addQuyTrinh(Integer baiKiemTraId, Integer quyTrinhId, Integer thuTu) {
		if (baiKiemTraQuyTrinhRepository.existsByBaiKiemTra_IdAndQuyTrinh_Id(baiKiemTraId, quyTrinhId)) {
			throw new IllegalArgumentException("Quy trình đã tồn tại trong bài kiểm tra này");
		}
		BaiKiemTra baiKiemTra = findById(baiKiemTraId);
		QuyTrinh quyTrinh = quyTrinhService.findById(quyTrinhId);

		BaiKiemTraQuyTrinh lienKet = new BaiKiemTraQuyTrinh();
		lienKet.setBaiKiemTra(baiKiemTra);
		lienKet.setQuyTrinh(quyTrinh);
		lienKet.setThuTu(thuTu != null ? thuTu : 0);
		baiKiemTraQuyTrinhRepository.save(lienKet);
	}

	@Override
	@Transactional
	public void removeQuyTrinh(Integer baiKiemTraId, Integer quyTrinhId) {
		baiKiemTraQuyTrinhRepository.deleteByBaiKiemTra_IdAndQuyTrinh_Id(baiKiemTraId, quyTrinhId);
	}

	@Override
	public List<BaiKiemTra> findChuaLamByNguoiDungId(Integer nguoiDungId, String khoaPhongId) {
		return baiKiemTraRepository.findChuaLamByNguoiDungId(nguoiDungId, khoaPhongId);
	}

	@Override
	public BaiKiemTra save(BaiKiemTra baiKiemTra) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<BaiKiemTra> findByKP(String khoaPhongId) {
		return baiKiemTraRepository.findByKP(khoaPhongId);
	}

	@Override
	public List<BaiKiemTra> findBaiKiemTraByKP(String khoaPhongId) {

		return baiKiemTraRepository.findBaiKiemTraByKP(khoaPhongId);
	}
}