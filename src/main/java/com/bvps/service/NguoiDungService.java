package com.bvps.service;

import java.util.List;

import com.bvps.model.NguoiDung;

public interface NguoiDungService {

	List<NguoiDung> findAll();

	List<NguoiDung> findAllActive();

	NguoiDung findById(Integer id);

	NguoiDung findByTaiKhoan(String taiKhoan);

	NguoiDung save(NguoiDung nguoiDung);

	NguoiDung update(Integer id, NguoiDung nguoiDung);

	/** Xóa mềm: set xoa = 1 */
	void softDelete(Integer id);

	List<NguoiDung> findByKhoaPhong(String khoaPhongId);

	List<NguoiDung> findByRole(String role);

}
