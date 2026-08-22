package com.bvps.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.bvps.model.CauHoi;
import com.bvps.model.QuyTrinh;

import java.util.List;

@Repository
public interface CauHoiRepository extends JpaRepository<CauHoi, Integer> {

	List<CauHoi> findByQuyTrinh_IdOrderByThuTu(Integer quyTrinhId);

	List<CauHoi> findByQuyTrinh_IdAndLoaiCauHoi(Integer quyTrinhId, String loaiCauHoi);

	List<CauHoi> findByTrangThai(Integer trangThai);

	@Query("""
			    SELECT c FROM CauHoi c
			    JOIN c.quyTrinh q
			    JOIN q.baiKiemTraQuyTrinhs bkq
			    WHERE bkq.baiKiemTra.id = :baiKiemTraId
			    ORDER BY bkq.thuTu, c.thuTu
			""")
	List<CauHoi> findByBaiKiemTraId(@Param("baiKiemTraId") Integer baiKiemTraId);

	long countByQuyTrinh_Id(Integer quyTrinhId);
	
	@Query("""
		    SELECT c FROM CauHoi c
		    JOIN c.quyTrinh q
		    JOIN q.khoaPhong k
		    WHERE k.id =:khoaPhongId
		""")
	List<CauHoi> findByKP(@Param("khoaPhongId") String khoaPhongId);

	
	
	
}