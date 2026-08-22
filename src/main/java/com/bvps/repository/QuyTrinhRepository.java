package com.bvps.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.bvps.model.QuyTrinh;

import java.util.List;

@Repository
public interface QuyTrinhRepository extends JpaRepository<QuyTrinh, Integer> {

	List<QuyTrinh> findByTrangThai(Integer trangThai);

	List<QuyTrinh> findByLoaiQuyTrinh(String loaiQuyTrinh);

	List<QuyTrinh> findByTenQuyTrinhContainingIgnoreCase(String tenQuyTrinh);

	List<QuyTrinh> findBySoContainingIgnoreCase(String so);

	@Query("""
			    SELECT q FROM QuyTrinh q
			    WHERE (:ten IS NULL OR LOWER(q.tenQuyTrinh) LIKE LOWER(CONCAT('%', :ten, '%')))
			      AND (:loai IS NULL OR q.loaiQuyTrinh = :loai)
			      AND (:trangThai IS NULL OR q.trangThai = :trangThai)
			    ORDER BY q.ngayBanHanh DESC
			""")
	List<QuyTrinh> search(@Param("ten") String ten, @Param("loai") String loai, @Param("trangThai") Integer trangThai);

	@Query("""
			    SELECT q FROM QuyTrinh q
			    JOIN q.baiKiemTraQuyTrinhs bkq
			    WHERE bkq.baiKiemTra.id = :baiKiemTraId
			    ORDER BY bkq.thuTu
			""")
	List<QuyTrinh> findByBaiKiemTraId(@Param("baiKiemTraId") Integer baiKiemTraId);

	@Query("""
			    SELECT q FROM QuyTrinh q
				WHERE q.khoaPhong.id = :khoaPhongId
			""")
	List<QuyTrinh> findByKP(@Param("khoaPhongId") String khoaPhongId);

}
