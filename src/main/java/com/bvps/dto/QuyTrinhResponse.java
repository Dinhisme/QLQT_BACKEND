package com.bvps.dto;

import java.util.List;

import com.bvps.model.CauHoi;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuyTrinhResponse {
	private Integer id;

	private String so;

	private String tenQuyTrinh;

	private String loaiQuyTrinh;

	private List<CauHoi> cauHois;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getSo() {
		return so;
	}

	public void setSo(String so) {
		this.so = so;
	}

	public String getTenQuyTrinh() {
		return tenQuyTrinh;
	}

	public void setTenQuyTrinh(String tenQuyTrinh) {
		this.tenQuyTrinh = tenQuyTrinh;
	}

	public List<CauHoi> getCauHois() {
		return cauHois;
	}

	public void setCauHois(List<CauHoi> cauHois) {
		this.cauHois = cauHois;
	}

	public String getLoaiQuyTrinh() {
		return loaiQuyTrinh;
	}

	public void setLoaiQuyTrinh(String loaiQuyTrinh) {
		this.loaiQuyTrinh = loaiQuyTrinh;
	}

}
