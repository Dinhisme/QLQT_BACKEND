package com.bvps.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.bvps.model.KetQuaLamBai;

import java.util.List;
import java.util.Optional;

@Repository
public interface KetQuaLamBaiRepository extends JpaRepository<KetQuaLamBai, Integer> {

	boolean existsByBaiKiemTra_Id(Integer baiKiemTraId);

	List<KetQuaLamBai> findByNguoiDung_Id(Integer nguoiDungId);

	@Query("""
			    SELECT kq FROM KetQuaLamBai kq
				WHERE kq.baiKiemTra.khoaPhong.id =:khoaPhongId
			""")
	List<KetQuaLamBai> findByKhoaPhongId(String khoaPhongId);

	List<KetQuaLamBai> findByBaiKiemTra_Id(Integer baiKiemTraId);

	List<KetQuaLamBai> findByNguoiDung_IdAndTrangThai(Integer nguoiDungId, Integer trangThai);

	Optional<KetQuaLamBai> findByNguoiDung_IdAndBaiKiemTra_Id(Integer nguoiDungId, Integer baiKiemTraId);

	Optional<KetQuaLamBai> findByNguoiDung_IdAndBaiKiemTra_IdAndTrangThai(Integer nguoiDungId, Integer baiKiemTraId,
			Integer trangThai);

	boolean existsByNguoiDung_IdAndBaiKiemTra_Id(Integer nguoiDungId, Integer baiKiemTraId);

	@Query("""
			    SELECT kq FROM KetQuaLamBai kq
			    WHERE kq.baiKiemTra.id = :baiKiemTraId
			    ORDER BY kq.tongDiem DESC
			""")
	List<KetQuaLamBai> findBangDiemByBaiKiemTraId(@Param("baiKiemTraId") Integer baiKiemTraId);

	@Query("""
			    SELECT AVG(kq.tongDiem) FROM KetQuaLamBai kq
			    WHERE kq.baiKiemTra.id = :baiKiemTraId
			      AND kq.trangThai = 2
			""")
	Double avgDiemByBaiKiemTraId(@Param("baiKiemTraId") Integer baiKiemTraId);
}