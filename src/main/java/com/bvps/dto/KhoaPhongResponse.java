package com.bvps.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class KhoaPhongResponse {
	private String id;

	private String ten;

	private Integer totalNguoiDungs;

	private List<String> baiKiemTraResponses;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getTen() {
		return ten;
	}

	public void setTen(String ten) {
		this.ten = ten;
	}

	public Integer getTotalNguoiDungs() {
		return totalNguoiDungs;
	}

	public void setTotalNguoiDungs(Integer totalNguoiDungs) {
		this.totalNguoiDungs = totalNguoiDungs;
	}

	public List<String> getBaiKiemTraResponses() {
		return baiKiemTraResponses;
	}

	public void setBaiKiemTraResponses(List<String> baiKiemTraResponses) {
		this.baiKiemTraResponses = baiKiemTraResponses;
	}

}
