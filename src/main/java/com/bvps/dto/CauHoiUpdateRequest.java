package com.bvps.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CauHoiUpdateRequest {
	private Integer quyTrinhId; // id của quy trình
	private String noiDung;
	private String loaiCauHoi; // 'tracnghiem' | 'dungSai'
	private Integer thuTu;
	private Integer trangThai;
	private List<DapAnUpdateRequest> dapAns;
	private int indexDapAnDung; // vị trí (0-based) của đáp án đúng

	public Integer getQuyTrinhId() {
		return quyTrinhId;
	}

	public void setQuyTrinhId(Integer quyTrinhId) {
		this.quyTrinhId = quyTrinhId;
	}

	public String getNoiDung() {
		return noiDung;
	}

	public void setNoiDung(String noiDung) {
		this.noiDung = noiDung;
	}

	public String getLoaiCauHoi() {
		return loaiCauHoi;
	}

	public void setLoaiCauHoi(String loaiCauHoi) {
		this.loaiCauHoi = loaiCauHoi;
	}

	public Integer getThuTu() {
		return thuTu;
	}

	public void setThuTu(Integer thuTu) {
		this.thuTu = thuTu;
	}

	public Integer getTrangThai() {
		return trangThai;
	}

	public void setTrangThai(Integer trangThai) {
		this.trangThai = trangThai;
	}

	public List<DapAnUpdateRequest> getDapAns() {
		return dapAns;
	}

	public void setDapAns(List<DapAnUpdateRequest> dapAns) {
		this.dapAns = dapAns;
	}

	public int getIndexDapAnDung() {
		return indexDapAnDung;
	}

	public void setIndexDapAnDung(int indexDapAnDung) {
		this.indexDapAnDung = indexDapAnDung;
	}

}
