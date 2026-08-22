package com.bvps.dto;

import java.util.List;

import com.bvps.model.BaiKiemTra;
import com.bvps.model.KetQuaLamBai;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TrangChu {
	private int soLuongQT;
	private int soLuongCH;
	private int soLuongBKT;

	private List<BaiKiemTraTrangChu> listTongBktr;
	private List<BaiKiemTraTrangChu> listTongBktrChuaLam;
	private List<KetQuaBKTRResponse> listKq;

	public int getSoLuongQT() {
		return soLuongQT;
	}

	public void setSoLuongQT(int soLuongQT) {
		this.soLuongQT = soLuongQT;
	}

	public int getSoLuongCH() {
		return soLuongCH;
	}

	public void setSoLuongCH(int soLuongCH) {
		this.soLuongCH = soLuongCH;
	}

	public int getSoLuongBKT() {
		return soLuongBKT;
	}

	public void setSoLuongBKT(int soLuongBKT) {
		this.soLuongBKT = soLuongBKT;
	}

	public List<KetQuaBKTRResponse> getListKq() {
		return listKq;
	}

	public void setListKq(List<KetQuaBKTRResponse> listKq) {
		this.listKq = listKq;
	}

	public List<BaiKiemTraTrangChu> getListTongBktr() {
		return listTongBktr;
	}

	public void setListTongBktr(List<BaiKiemTraTrangChu> listTongBktr) {
		this.listTongBktr = listTongBktr;
	}

	public List<BaiKiemTraTrangChu> getListTongBktrChuaLam() {
		return listTongBktrChuaLam;
	}

	public void setListTongBktrChuaLam(List<BaiKiemTraTrangChu> listTongBktrChuaLam) {
		this.listTongBktrChuaLam = listTongBktrChuaLam;
	}



}
