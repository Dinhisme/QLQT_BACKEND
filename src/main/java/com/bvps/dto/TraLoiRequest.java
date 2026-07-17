package com.bvps.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//DTO trả lời 1 câu
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TraLoiRequest {
	private Integer cauHoiId;
	private Integer dapAnChonId; // null = bỏ qua

	public Integer getCauHoiId() {
		return cauHoiId;
	}

	public void setCauHoiId(Integer cauHoiId) {
		this.cauHoiId = cauHoiId;
	}

	public Integer getDapAnChonId() {
		return dapAnChonId;
	}

	public void setDapAnChonId(Integer dapAnChonId) {
		this.dapAnChonId = dapAnChonId;
	}

}
