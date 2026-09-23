package com.bvps.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.bvps.model.KetQuaChiTiet;

import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;


@Repository
public interface KetQuaChiTietRepository extends JpaRepository<KetQuaChiTiet, Integer> {
	
	boolean existsByCauHoi_Id(Integer cauHoiId);

	List<KetQuaChiTiet> findByKetQua_Id(Integer ketQuaId);

	Optional<KetQuaChiTiet> findByKetQua_IdAndCauHoi_Id(Integer ketQuaId, Integer cauHoiId);

	long countByKetQua_IdAndLaDung(Integer ketQuaId, Boolean laDung);
	
	@Query(value = "SELECT COUNT(kc.dapAnChonId) FROM KETQUA_CHITIET kc WHERE kc.ketQuaId =:ketQuaId", nativeQuery = true)
	Integer soLuongCauLam(@Param("ketQuaId") Integer ketQuaId);

	@Modifying
	@Transactional
	@Query(value = "UPDATE KETQUA_CHITIET kc SET kc.laDung = CASE WHEN kc.dapAnChon.id = c.dapAnDung.id THEN true ELSE false END FROM KETQUA_CHITIET kc JOIN kc.cauHoi c WHERE kc.ketQua.id =:ketQuaId", nativeQuery = true)
	int chamDiemTuDong(@Param("ketQuaId") Integer ketQuaId);

}
