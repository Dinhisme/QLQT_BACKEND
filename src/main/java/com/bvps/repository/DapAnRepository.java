package com.bvps.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bvps.model.DapAn;

import java.util.List;

@Repository
public interface DapAnRepository extends JpaRepository<DapAn, Integer> {

	List<DapAn> findByCauHoi_IdOrderByThuTu(Integer cauHoiId);

	void deleteByCauHoi_Id(Integer cauHoiId);
}