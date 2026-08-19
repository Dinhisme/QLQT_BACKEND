package com.bvps.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.bvps.model.NguoiDung;

@Repository
public interface NguoiDungRepository extends JpaRepository<NguoiDung, Integer> {

	@Query(value = "SELECT * FROM NguoiDung u WHERE u.taiKhoan =:taiKhoan", nativeQuery = true)
	Optional<NguoiDung> findByTaiKhoan(String taiKhoan);
	
	@Query(value = "SELECT * FROM NGUOIDUNG WHERE NGUOIDUNG.xoa != 2 ORDER BY NGUOIDUNG.khoaPhongId ASC", nativeQuery = true)
	public List<NguoiDung> getALLByKP();

	boolean existsByTaiKhoan(String taiKhoan);

	List<NguoiDung> findByXoa(Integer xoa);

	List<NguoiDung> findByKhoaPhong_Id(String khoaPhongId);

	List<NguoiDung> findByRole(String role);

	@Query("SELECT u FROM NguoiDung u WHERE u.xoa = 0 OR u.xoa IS NULL")
	List<NguoiDung> findAllActive();

	@Query("SELECT u FROM NguoiDung u WHERE u.taiKhoan = :taiKhoan AND (u.xoa = 0 OR u.xoa IS NULL)")
	Optional<NguoiDung> findActiveByTaiKhoan(@Param("taiKhoan") String taiKhoan);

}
