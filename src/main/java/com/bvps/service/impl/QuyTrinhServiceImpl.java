package com.bvps.service.impl;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bvps.model.QuyTrinh;
import com.bvps.repository.QuyTrinhRepository;
import com.bvps.service.QuyTrinhService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class QuyTrinhServiceImpl implements QuyTrinhService {

	@Autowired
	private QuyTrinhRepository quyTrinhRepository;

	@Override
	public List<QuyTrinh> findAll() {
		return quyTrinhRepository.findAll();
	}

	@Override
	public QuyTrinh findById(Integer id) {
		return quyTrinhRepository.findById(id)
				.orElseThrow(() -> new EntityNotFoundException("Không tìm thấy quy trình với id: " + id));
	}

	@Override
	@Transactional
	public QuyTrinh save(QuyTrinh quyTrinh) {
		return quyTrinhRepository.save(quyTrinh);
	}

	@Override
	@Transactional
	public QuyTrinh update(Integer id, QuyTrinh quyTrinh) {
		QuyTrinh existing = findById(id);
		existing.setSo(quyTrinh.getSo());
		existing.setTenQuyTrinh(quyTrinh.getTenQuyTrinh());
		existing.setNgayBanHanh(quyTrinh.getNgayBanHanh());
		existing.setLoaiQuyTrinh(quyTrinh.getLoaiQuyTrinh());
		existing.setPhamVi(quyTrinh.getPhamVi());
		existing.setViTriLuu(quyTrinh.getViTriLuu());

		if (!quyTrinh.getDuongDan().equals("")) {
			existing.setDuongDan(quyTrinh.getDuongDan());
		}
		existing.setTrangThai(quyTrinh.getTrangThai());
		return quyTrinhRepository.save(existing);
	}

	@Override
	@Transactional
	public void delete(Integer id) {
		QuyTrinh existing = findById(id);
		quyTrinhRepository.delete(existing);
	}

	@Override
	public List<QuyTrinh> search(String ten, String loai, Integer trangThai) {
		return quyTrinhRepository.search(ten, loai, trangThai);
	}

	@Override
	public List<QuyTrinh> findByBaiKiemTraId(Integer baiKiemTraId) {
		return quyTrinhRepository.findByBaiKiemTraId(baiKiemTraId);
	}

	@Override
	public List<QuyTrinh> findByKP(String khoaPhongId) {
		return quyTrinhRepository.findByKP(khoaPhongId);
	}
	
	
	
}