package com.bvps.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuyTrinhSearch {

	private Integer id;

	private String so;

	private String tenQuyTrinh;

	private String loaiQuyTrinh;

	private LocalDate ngayBanHanh;

	private String tenKhoaPhong;

	private String phamVi;

	private String viTriLuu;

	private String duongDan;

	private Integer trangThai;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getSo() {
		return so;
	}

	public void setSo(String so) {
		this.so = so;
	}

	public String getTenQuyTrinh() {
		return tenQuyTrinh;
	}

	public void setTenQuyTrinh(String tenQuyTrinh) {
		this.tenQuyTrinh = tenQuyTrinh;
	}

	public String getLoaiQuyTrinh() {
		return loaiQuyTrinh;
	}

	public void setLoaiQuyTrinh(String loaiQuyTrinh) {
		this.loaiQuyTrinh = loaiQuyTrinh;
	}

	public LocalDate getNgayBanHanh() {
		return ngayBanHanh;
	}

	public void setNgayBanHanh(LocalDate ngayBanHanh) {
		this.ngayBanHanh = ngayBanHanh;
	}

	public String getTenKhoaPhong() {
		return tenKhoaPhong;
	}

	public void setTenKhoaPhong(String tenKhoaPhong) {
		this.tenKhoaPhong = tenKhoaPhong;
	}

	public String getPhamVi() {
		return phamVi;
	}

	public void setPhamVi(String phamVi) {
		this.phamVi = phamVi;
	}

	public String getViTriLuu() {
		return viTriLuu;
	}

	public void setViTriLuu(String viTriLuu) {
		this.viTriLuu = viTriLuu;
	}

	public String getDuongDan() {
		return duongDan;
	}

	public void setDuongDan(String duongDan) {
		this.duongDan = duongDan;
	}

	public Integer getTrangThai() {
		return trangThai;
	}

	public void setTrangThai(Integer trangThai) {
		this.trangThai = trangThai;
	}

}
