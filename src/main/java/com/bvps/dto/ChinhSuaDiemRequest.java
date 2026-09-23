package com.bvps.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChinhSuaDiemRequest {
	private Integer diemMoi;

	public Integer getDiemMoi() {
		return diemMoi;
	}

	public void setDiemMoi(Integer diemMoi) {
		this.diemMoi = diemMoi;
	}

}
