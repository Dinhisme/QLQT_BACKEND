package com.bvps.dto;

import java.util.List;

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
	private int soLuongKQLB;

	private List<KetQuaLamBai> listKq;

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

	public List<KetQuaLamBai> getListKq() {
		return listKq;
	}

	public void setListKq(List<KetQuaLamBai> listKq) {
		this.listKq = listKq;
	}

	public int getSoLuongKQLB() {
		return soLuongKQLB;
	}

	public void setSoLuongKQLB(int soLuongKQLB) {
		this.soLuongKQLB = soLuongKQLB;
	}

}
