package com.bvps.service.impl;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bvps.model.BaiKiemTra;
import com.bvps.model.BaiKiemTraQuyTrinh;
import com.bvps.model.QuyTrinh;
import com.bvps.repository.BaiKiemTraQuyTrinhRepository;
import com.bvps.repository.BaiKiemTraRepository;
import com.bvps.service.BaiKiemTraService;
import com.bvps.service.QuyTrinhService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BaiKiemTraServiceImpl implements BaiKiemTraService {

	@Autowired
	private BaiKiemTraRepository baiKiemTraRepository;
	
	@Autowired
	private BaiKiemTraQuyTrinhRepository baiKiemTraQuyTrinhRepository;
	
	@Autowired
	private QuyTrinhService quyTrinhService;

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
	public BaiKiemTra save(BaiKiemTra baiKiemTra) {
		return baiKiemTraRepository.save(baiKiemTra);
	}

	@Override
	@Transactional
	public BaiKiemTra update(Integer id, BaiKiemTra baiKiemTra) {
		BaiKiemTra existing = findById(id);
		existing.setTenBaiKiem(baiKiemTra.getTenBaiKiem());
		existing.setMoTa(baiKiemTra.getMoTa());
		existing.setTrangThai(baiKiemTra.getTrangThai());
		return baiKiemTraRepository.save(existing);
	}

	@Override
	@Transactional
	public void delete(Integer id) {
		BaiKiemTra existing = findById(id);
		baiKiemTraRepository.delete(existing);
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
		baiKiemTraQuyTrinhRepository.save(lienKet);
	}

	@Override
	@Transactional
	public void removeQuyTrinh(Integer baiKiemTraId, Integer quyTrinhId) {
		baiKiemTraQuyTrinhRepository.deleteByBaiKiemTra_IdAndQuyTrinh_Id(baiKiemTraId, quyTrinhId);
	}

	@Override
	public List<BaiKiemTra> findChuaLamByNguoiDungId(Integer nguoiDungId) {
		return baiKiemTraRepository.findChuaLamByNguoiDungId(nguoiDungId);
	}
}