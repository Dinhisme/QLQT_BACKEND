package com.bvps.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.bvps.model.BaiKiemTra;

import java.util.List;

@Repository
public interface BaiKiemTraRepository extends JpaRepository<BaiKiemTra, Integer> {

	List<BaiKiemTra> findByTrangThai(Integer trangThai);

	List<BaiKiemTra> findByTenBaiKiemContainingIgnoreCase(String tenBaiKiem);

	@Query("""
			    SELECT b FROM BaiKiemTra b
			    JOIN b.baiKiemTraQuyTrinhs bkq
			    WHERE bkq.quyTrinh.id = :quyTrinhId
			""")
	List<BaiKiemTra> findByQuyTrinhId(@Param("quyTrinhId") Integer quyTrinhId);

	@Query("""
			    SELECT b FROM BaiKiemTra b
			    JOIN b.baiKiemTraKhoaPhongs bk
			    WHERE bk.khoaPhong.id IN (:khoaPhongId, 'all')
			      AND b.trangThai = 1
			      AND b.id NOT IN (	
			          SELECT kq.baiKiemTra.id
			          FROM KetQuaLamBai kq
			          WHERE kq.nguoiDung.id = :nguoiDungId
			            AND kq.thoiGianNop IS NOT NULL
			      )
			""")
	List<BaiKiemTra> findChuaLamByNguoiDungId(@Param("nguoiDungId") Integer nguoiDungId,
			@Param("khoaPhongId") String khoaPhongId);

	@Query("""
			    SELECT b FROM BaiKiemTra b
			    JOIN b.baiKiemTraKhoaPhongs bk
			    WHERE bk.khoaPhong.id IN(:khoaPhongId, 'all')

			""")
	List<BaiKiemTra> findBaiKiemTraByKP(@Param("khoaPhongId") String khoaPhongId);

	@Query("""
			    SELECT b FROM BaiKiemTra b
				WHERE b.khoaPhong.id = :khoaPhongId
			""")
	List<BaiKiemTra> findByKP(@Param("khoaPhongId") String khoaPhongId);

}