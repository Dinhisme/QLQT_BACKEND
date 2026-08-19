package com.bvps.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bvps.model.KhoaPhong;

import java.util.List;

@Repository
public interface KhoaPhongRepository extends JpaRepository<KhoaPhong, String> {

	List<KhoaPhong> findByTenContainingIgnoreCase(String ten);
	
	
}
