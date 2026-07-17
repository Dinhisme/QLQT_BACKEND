package com.bvps.service;

import java.util.List;

import com.bvps.model.KhoaPhong;

public interface KhoaPhongService {

	List<KhoaPhong> findAll();

	KhoaPhong findById(String id);

	KhoaPhong save(KhoaPhong khoaPhong);

	KhoaPhong update(String id, KhoaPhong khoaPhong);

	void delete(String id);

	List<KhoaPhong> search(String ten);
}
