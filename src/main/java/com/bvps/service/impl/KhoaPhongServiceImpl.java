package com.bvps.service.impl;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bvps.model.KhoaPhong;
import com.bvps.repository.KhoaPhongRepository;
import com.bvps.service.KhoaPhongService;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class KhoaPhongServiceImpl implements KhoaPhongService {
	@Autowired
	private KhoaPhongRepository khoaPhongRepository;

	@Override
	public List<KhoaPhong> findAll() {
		return khoaPhongRepository.findAll();
	}

	@Override
	public KhoaPhong findById(String id) {
		return khoaPhongRepository.findById(id)
				.orElseThrow(() -> new EntityNotFoundException("Không tìm thấy khoa/phòng với id: " + id));
	}

	@Override
	@Transactional
	public KhoaPhong save(KhoaPhong khoaPhong) {

		if (khoaPhongRepository.existsById(khoaPhong.getId())) {
			throw new IllegalArgumentException("ID đã tồn tại: " + khoaPhong.getId());
		}

		return khoaPhongRepository.save(khoaPhong);
	}

	@Override
	@Transactional
	public KhoaPhong update(String id, KhoaPhong khoaPhong) {
		KhoaPhong existing = findById(id);
		existing.setTen(khoaPhong.getTen());
		return khoaPhongRepository.save(existing);
	}

	@Override
	@Transactional
	public void delete(String id) {
		KhoaPhong existing = findById(id);
		khoaPhongRepository.delete(existing);
	}

	@Override
	public List<KhoaPhong> search(String ten) {
		return khoaPhongRepository.findByTenContainingIgnoreCase(ten);
	}
}
