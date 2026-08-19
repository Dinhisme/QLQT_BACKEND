package com.bvps.service.impl;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bvps.model.NguoiDung;
import com.bvps.repository.NguoiDungRepository;
import com.bvps.service.NguoiDungService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NguoiDungServiceImpl implements NguoiDungService {

	@Autowired
	private NguoiDungRepository nguoiDungRepository;

	@Override
	public List<NguoiDung> findAll() {
		return nguoiDungRepository.getALLByKP();
	}

	@Override
	public List<NguoiDung> findAllActive() {
		return nguoiDungRepository.findAllActive();
	}

	@Override
	public NguoiDung findById(Integer id) {
		return nguoiDungRepository.findById(id)
				.orElseThrow(() -> new EntityNotFoundException("Không tìm thấy người dùng với id: " + id));
	}

	@Override
	public NguoiDung findByTaiKhoan(String taiKhoan) {
		return nguoiDungRepository.findByTaiKhoan(taiKhoan)
				.orElseThrow(() -> new EntityNotFoundException("Không tìm thấy tài khoản: " + taiKhoan));
	}

	@Override
	@Transactional
	public NguoiDung save(NguoiDung nguoiDung) {
		if (nguoiDungRepository.existsByTaiKhoan(nguoiDung.getTaiKhoan())) {
			throw new IllegalArgumentException("Tài khoản đã tồn tại: " + nguoiDung.getTaiKhoan());
		}
		return nguoiDungRepository.save(nguoiDung);
	}

	@Override
	@Transactional
	public NguoiDung update(Integer id, NguoiDung nguoiDung) {
		NguoiDung existing = findById(id);
		existing.setHoTen(nguoiDung.getHoTen());
		existing.setRole(nguoiDung.getRole());
		existing.setKhoaPhong(nguoiDung.getKhoaPhong());
		existing.setXoa(nguoiDung.getXoa());
		existing.setMatKhau(nguoiDung.getMatKhau());
		// Không cho phép đổi tài khoản
		return nguoiDungRepository.save(existing);
	}

	@Override
	@Transactional
	public void softDelete(Integer id) {
		NguoiDung existing = findById(id);
		existing.setXoa(2);
		nguoiDungRepository.save(existing);
	}

	@Override
	public List<NguoiDung> findByKhoaPhong(String khoaPhongId) {
		return nguoiDungRepository.findByKhoaPhong_Id(khoaPhongId);
	}

	@Override
	public List<NguoiDung> findByRole(String role) {
		return nguoiDungRepository.findByRole(role);
	}
}
