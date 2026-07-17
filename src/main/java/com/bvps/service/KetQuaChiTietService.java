package com.bvps.service;

import java.util.List;

import com.bvps.model.KetQuaChiTiet;

public interface KetQuaChiTietService {

	List<KetQuaChiTiet> findByKetQuaId(Integer ketQuaId);

	KetQuaChiTiet findByKetQuaIdAndCauHoiId(Integer ketQuaId, Integer cauHoiId);

	long countDung(Integer ketQuaId);

	long countSai(Integer ketQuaId);
}
