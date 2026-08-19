package com.bvps.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.bvps.model.BaiKiemTraKhoaPhong;

@Repository
public interface BaiKiemTraKhoaPhongRepository extends JpaRepository<BaiKiemTraKhoaPhong, Integer> {

	@Modifying
	@Query("DELETE FROM BaiKiemTraKhoaPhong b WHERE b.baiKiemTra.id = :baiKiemTraId")
	void deleteByBaiKiemTraId(@Param("baiKiemTraId") Integer baiKiemTraId);

}
