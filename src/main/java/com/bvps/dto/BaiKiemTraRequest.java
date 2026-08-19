package com.bvps.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class BaiKiemTraRequest {
	private String tenBaiKiem;
	private String moTa;
	private Integer trangThai;
	private Integer tronCauHoi;

	private LocalDateTime thoiGianBatDau;

	private LocalDateTime thoiGianKetThuc;

	private Integer thoiGianLamBai;

	private List<Integer> quyTrinhIds;

	private List<String> khoaPhongIds;

	public String getTenBaiKiem() {
		return tenBaiKiem;
	}

	public void setTenBaiKiem(String tenBaiKiem) {
		this.tenBaiKiem = tenBaiKiem;
	}

	public String getMoTa() {
		return moTa;
	}

	public void setMoTa(String moTa) {
		this.moTa = moTa;
	}

	public Integer getTrangThai() {
		return trangThai;
	}

	public void setTrangThai(Integer trangThai) {
		this.trangThai = trangThai;
	}

	public Integer getTronCauHoi() {
		return tronCauHoi;
	}

	public void setTronCauHoi(Integer tronCauHoi) {
		this.tronCauHoi = tronCauHoi;
	}

	public LocalDateTime getThoiGianBatDau() {
		return thoiGianBatDau;
	}

	public void setThoiGianBatDau(LocalDateTime thoiGianBatDau) {
		this.thoiGianBatDau = thoiGianBatDau;
	}

	public LocalDateTime getThoiGianKetThuc() {
		return thoiGianKetThuc;
	}

	public void setThoiGianKetThuc(LocalDateTime thoiGianKetThuc) {
		this.thoiGianKetThuc = thoiGianKetThuc;
	}

	public Integer getThoiGianLamBai() {
		return thoiGianLamBai;
	}

	public void setThoiGianLamBai(Integer thoiGianLamBai) {
		this.thoiGianLamBai = thoiGianLamBai;
	}

	public List<Integer> getQuyTrinhIds() {
		return quyTrinhIds;
	}

	public void setQuyTrinhIds(List<Integer> quyTrinhIds) {
		this.quyTrinhIds = quyTrinhIds;
	}

	public List<String> getKhoaPhongIds() {
		return khoaPhongIds;
	}

	public void setKhoaPhongIds(List<String> khoaPhongIds) {
		this.khoaPhongIds = khoaPhongIds;
	}

}
