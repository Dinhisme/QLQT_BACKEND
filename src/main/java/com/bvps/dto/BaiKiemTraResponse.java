package com.bvps.dto;

import java.time.LocalDateTime;
import java.util.List;

import com.bvps.model.KhoaPhong;
import com.bvps.model.QuyTrinh;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BaiKiemTraResponse {

	private Integer id;
	private String tenBaiKiem;
	private String moTa;
	private LocalDateTime ngayTao;
	private Integer trangThai;
	private Integer tronCauHoi;

	private Integer tongSoCauHoi;
	private Double diemTrungBinh;
	private Integer tongSoLuotThi;
	private Double tiLeDat;

	private LocalDateTime thoiGianBatDau;
	private LocalDateTime thoiGianKetThuc;
	private Integer thoiGianLamBai;

	private List<QuyTrinhResponse> quyTrinhs;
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

	public Integer getTronCauHoi() {
		return tronCauHoi;
	}

	public void setTronCauHoi(Integer tronCauHoi) {
		this.tronCauHoi = tronCauHoi;
	}

	public Integer getTongSoCauHoi() {
		return tongSoCauHoi;
	}

	public void setTongSoCauHoi(Integer tongSoCauHoi) {
		this.tongSoCauHoi = tongSoCauHoi;
	}

	public Double getDiemTrungBinh() {
		return diemTrungBinh;
	}

	public void setDiemTrungBinh(Double diemTrungBinh) {
		this.diemTrungBinh = diemTrungBinh;
	}

	public Integer getTongSoLuotThi() {
		return tongSoLuotThi;
	}

	public void setTongSoLuotThi(Integer tongSoLuotThi) {
		this.tongSoLuotThi = tongSoLuotThi;
	}

	public Double getTiLeDat() {
		return tiLeDat;
	}

	public void setTiLeDat(Double tiLeDat) {
		this.tiLeDat = tiLeDat;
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

	public List<QuyTrinhResponse> getQuyTrinhs() {
		return quyTrinhs;
	}

	public void setQuyTrinhs(List<QuyTrinhResponse> quyTrinhs) {
		this.quyTrinhs = quyTrinhs;
	}

	public List<KhoaPhongResponse> getKhoaPhongs() {
		return khoaPhongs;
	}

	public void setKhoaPhongs(List<KhoaPhongResponse> khoaPhongs) {
		this.khoaPhongs = khoaPhongs;
	}

}
