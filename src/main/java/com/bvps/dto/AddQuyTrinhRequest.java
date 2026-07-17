package com.bvps.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//DTO thêm quy trình vào bài kiểm tra
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddQuyTrinhRequest {
	private Integer quyTrinhId;
	private Integer thuTu;

	public Integer getQuyTrinhId() {
		return quyTrinhId;
	}

	public void setQuyTrinhId(Integer quyTrinhId) {
		this.quyTrinhId = quyTrinhId;
	}

	public Integer getThuTu() {
		return thuTu;
	}

	public void setThuTu(Integer thuTu) {
		this.thuTu = thuTu;
	}

}
