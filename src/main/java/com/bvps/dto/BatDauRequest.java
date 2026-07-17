package com.bvps.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// DTO bắt đầu làm bài
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BatDauRequest {
	private Integer baiKiemTraId;
	private Integer nguoiDungId;

	public Integer getBaiKiemTraId() {
		return baiKiemTraId;
	}

	public void setBaiKiemTraId(Integer baiKiemTraId) {
		this.baiKiemTraId = baiKiemTraId;
	}

	public Integer getNguoiDungId() {
		return nguoiDungId;
	}

	public void setNguoiDungId(Integer nguoiDungId) {
		this.nguoiDungId = nguoiDungId;
	}

}
