package com.bvps.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class KetQuaBKTRResponse {

	private String tenBaiKiem;

	private Integer soLuongCauHoi;

	private Integer soLuongCauLam;
	
	private LocalDateTime thoiGianBat;

	private LocalDateTime thoiGianNop;
	
	private Integer tongDiem;

	private Integer trangThai;

	public String getTenBaiKiem() {
		return tenBaiKiem;
	}

	public void setTenBaiKiem(String tenBaiKiem) {
		this.tenBaiKiem = tenBaiKiem;
	}

	public Integer getSoLuongCauHoi() {
		return soLuongCauHoi;
	}

	public void setSoLuongCauHoi(Integer soLuongCauHoi) {
		this.soLuongCauHoi = soLuongCauHoi;
	}

	public Integer getSoLuongCauLam() {
		return soLuongCauLam;
	}

	public void setSoLuongCauLam(Integer soLuongCauLam) {
		this.soLuongCauLam = soLuongCauLam;
	}

	public LocalDateTime getThoiGianBat() {
		return thoiGianBat;
	}

	public void setThoiGianBat(LocalDateTime thoiGianBat) {
		this.thoiGianBat = thoiGianBat;
	}

	public LocalDateTime getThoiGianNop() {
		return thoiGianNop;
	}

	public void setThoiGianNop(LocalDateTime thoiGianNop) {
		this.thoiGianNop = thoiGianNop;
	}

	public Integer getTongDiem() {
		return tongDiem;
	}

	public void setTongDiem(Integer tongDiem) {
		this.tongDiem = tongDiem;
	}

	public Integer getTrangThai() {
		return trangThai;
	}

	public void setTrangThai(Integer trangThai) {
		this.trangThai = trangThai;
	}

}
