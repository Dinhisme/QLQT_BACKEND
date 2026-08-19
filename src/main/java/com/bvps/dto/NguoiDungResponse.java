package com.bvps.dto;

import java.util.List;

import com.bvps.model.KetQuaLamBai;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NguoiDungResponse {

	private Integer id;

	private String hoTen;

	private String taiKhoan;

	private String matKhau;

	private String role;

	private Integer xoa;

	private KhoaPhongResponse khoaPhong;

	private List<KetQuaLamBai> ketQuaLamBais;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getHoTen() {
		return hoTen;
	}

	public void setHoTen(String hoTen) {
		this.hoTen = hoTen;
	}

	public String getTaiKhoan() {
		return taiKhoan;
	}

	public void setTaiKhoan(String taiKhoan) {
		this.taiKhoan = taiKhoan;
	}

	public String getMatKhau() {
		return matKhau;
	}

	public void setMatKhau(String matKhau) {
		this.matKhau = matKhau;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public Integer getXoa() {
		return xoa;
	}

	public void setXoa(Integer xoa) {
		this.xoa = xoa;
	}

	public KhoaPhongResponse getKhoaPhong() {
		return khoaPhong;
	}

	public void setKhoaPhong(KhoaPhongResponse khoaPhong) {
		this.khoaPhong = khoaPhong;
	}

	public List<KetQuaLamBai> getKetQuaLamBais() {
		return ketQuaLamBais;
	}

	public void setKetQuaLamBais(List<KetQuaLamBai> ketQuaLamBais) {
		this.ketQuaLamBais = ketQuaLamBais;
	}

}
