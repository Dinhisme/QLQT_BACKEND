package com.bvps.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ThoiGianConLaiDTO {
	private Integer thoiGianConLaiRequest;

	public Integer getThoiGianConLaiRequest() {
		return thoiGianConLaiRequest;
	}

	public void setThoiGianConLaiRequest(Integer thoiGianConLaiRequest) {
		this.thoiGianConLaiRequest = thoiGianConLaiRequest;
	}

}
