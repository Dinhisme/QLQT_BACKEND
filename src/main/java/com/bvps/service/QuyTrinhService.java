package com.bvps.service;

import java.util.List;

import com.bvps.model.QuyTrinh;

public interface QuyTrinhService {

	List<QuyTrinh> findAll();

	QuyTrinh findById(Integer id);

	QuyTrinh save(QuyTrinh quyTrinh);

	QuyTrinh update(Integer id, QuyTrinh quyTrinh);

	void delete(Integer id);

	List<QuyTrinh> search(String ten, String loai, Integer trangThai);

	List<QuyTrinh> findByBaiKiemTraId(Integer baiKiemTraId);
	
	List<QuyTrinh> findByKP(String khoaPhongId);
}