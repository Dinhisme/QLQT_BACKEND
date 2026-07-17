package com.bvps.service.impl;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bvps.model.KetQuaChiTiet;
import com.bvps.repository.KetQuaChiTietRepository;
import com.bvps.service.KetQuaChiTietService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class KetQuaChiTietServiceImpl implements KetQuaChiTietService {

	@Autowired
	private KetQuaChiTietRepository ketQuaChiTietRepository;

	@Override
	public List<KetQuaChiTiet> findByKetQuaId(Integer ketQuaId) {
		return ketQuaChiTietRepository.findByKetQua_Id(ketQuaId);
	}

	@Override
	public KetQuaChiTiet findByKetQuaIdAndCauHoiId(Integer ketQuaId, Integer cauHoiId) {
		return ketQuaChiTietRepository.findByKetQua_IdAndCauHoi_Id(ketQuaId, cauHoiId)
				.orElseThrow(() -> new EntityNotFoundException(
						"Không tìm thấy chi tiết kết quả: ketQuaId=" + ketQuaId + ", cauHoiId=" + cauHoiId));
	}

	@Override
	public long countDung(Integer ketQuaId) {
		return ketQuaChiTietRepository.countByKetQua_IdAndLaDung(ketQuaId, true);
	}

	@Override
	public long countSai(Integer ketQuaId) {
		return ketQuaChiTietRepository.countByKetQua_IdAndLaDung(ketQuaId, false);
	}
}