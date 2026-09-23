package com.bvps.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.bvps.model.KhoaPhong;

import java.util.List;

@Repository
public interface KhoaPhongRepository extends JpaRepository<KhoaPhong, String> {

	List<KhoaPhong> findByTenContainingIgnoreCase(String ten);
	
	@Query(value = "SELECT * FROM KHOAPHONG ORDER BY CASE WHEN KHOAPHONG.id = 'ALL' THEN 0 ELSE 1 END ASC", nativeQuery = true)
	public List<KhoaPhong> getALLBySort();
	
	
}
