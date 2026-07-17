package com.bvps.service;

import java.util.List;

import com.bvps.model.DapAn;

public interface DapAnService {

	List<DapAn> findByCauHoiId(Integer cauHoiId);

	DapAn findById(Integer id);

	DapAn save(DapAn dapAn);

	DapAn update(Integer id, DapAn dapAn);

	void delete(Integer id);

	void deleteByCauHoiId(Integer cauHoiId);
}