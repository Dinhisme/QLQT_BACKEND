package com.bvps.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BaiKiemTraTrangChu {

	private Integer id;
	private String tenBaiKiem;
	private String moTa;
	private LocalDateTime ngayTao;
	private Integer trangThai;

	private Integer tongSoCauHoi;

	private LocalDateTime thoiGianBatDau;
	private LocalDateTime thoiGianKetThuc;
	private Integer thoiGianLamBai;

	private List<KhoaPhongResponse> khoaPhongs;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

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

	public LocalDateTime getNgayTao() {
		return ngayTao;
	}

	public void setNgayTao(LocalDateTime ngayTao) {
		this.ngayTao = ngayTao;
	}

	public Integer getTrangThai() {
		return trangThai;
	}

	public void setTrangThai(Integer trangThai) {
		this.trangThai = trangThai;
	}

	public Integer getTongSoCauHoi() {
		return tongSoCauHoi;
	}

	public void setTongSoCauHoi(Integer tongSoCauHoi) {
		this.tongSoCauHoi = tongSoCauHoi;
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

	public List<KhoaPhongResponse> getKhoaPhongs() {
		return khoaPhongs;
	}

	public void setKhoaPhongs(List<KhoaPhongResponse> khoaPhongs) {
		this.khoaPhongs = khoaPhongs;
	}

}
