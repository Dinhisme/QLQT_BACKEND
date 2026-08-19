package com.bvps.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.bvps.model.BaiKiemTraQuyTrinh;

import java.util.List;
import java.util.Optional;

@Repository
public interface BaiKiemTraQuyTrinhRepository extends JpaRepository<BaiKiemTraQuyTrinh, Integer> {

	List<BaiKiemTraQuyTrinh> findByBaiKiemTra_IdOrderByThuTu(Integer baiKiemTraId);

	List<BaiKiemTraQuyTrinh> findByQuyTrinh_Id(Integer quyTrinhId);

	Optional<BaiKiemTraQuyTrinh> findByBaiKiemTra_IdAndQuyTrinh_Id(Integer baiKiemTraId, Integer quyTrinhId);

	boolean existsByBaiKiemTra_IdAndQuyTrinh_Id(Integer baiKiemTraId, Integer quyTrinhId);

	void deleteByBaiKiemTra_IdAndQuyTrinh_Id(Integer baiKiemTraId, Integer quyTrinhId);

	@Modifying
	@Query("DELETE FROM BaiKiemTraQuyTrinh b WHERE b.baiKiemTra.id = :baiKiemTraId")
	void deleteByBaiKiemTraId(@Param("baiKiemTraId") Integer baiKiemTraId);
}