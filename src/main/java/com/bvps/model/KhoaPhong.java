package com.bvps.model;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "KHOAPHONG")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KhoaPhong {

	@Id
	@Column(name = "id", length = 10, nullable = false)
	private String id;

	@Column(name = "ten")
	private String ten;

	@OneToMany(mappedBy = "khoaPhong", fetch = FetchType.LAZY)
	private List<NguoiDung> nguoiDungs;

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

	public List<NguoiDung> getNguoiDungs() {
		return nguoiDungs;
	}

	public void setNguoiDungs(List<NguoiDung> nguoiDungs) {
		this.nguoiDungs = nguoiDungs;
	}

}