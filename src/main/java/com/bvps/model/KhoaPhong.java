package com.bvps.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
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

	@JsonIgnore
	@OneToMany(mappedBy = "khoaPhong", fetch = FetchType.LAZY)
	private List<NguoiDung> nguoiDungs;

	@JsonIgnore
	@OneToMany(mappedBy = "khoaPhong", fetch = FetchType.LAZY)
	private List<QuyTrinh> quyTrinhs;

	@JsonIgnore
	@OneToMany(mappedBy = "khoaPhong", fetch = FetchType.LAZY)
	private List<BaiKiemTra> baiKiemTras;

	@JsonIgnore
	@ManyToMany(mappedBy = "khoaPhong", fetch = FetchType.LAZY)
	private List<BaiKiemTraKhoaPhong> baiKiemTraKhoaPhongs;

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

	public List<QuyTrinh> getQuyTrinhs() {
		return quyTrinhs;
	}

	public void setQuyTrinhs(List<QuyTrinh> quyTrinhs) {
		this.quyTrinhs = quyTrinhs;
	}

	public List<BaiKiemTraKhoaPhong> getBaiKiemTraKhoaPhongs() {
		return baiKiemTraKhoaPhongs;
	}

	public void setBaiKiemTraKhoaPhongs(List<BaiKiemTraKhoaPhong> baiKiemTraKhoaPhongs) {
		this.baiKiemTraKhoaPhongs = baiKiemTraKhoaPhongs;
	}

	public List<BaiKiemTra> getBaiKiemTras() {
		return baiKiemTras;
	}

	public void setBaiKiemTras(List<BaiKiemTra> baiKiemTras) {
		this.baiKiemTras = baiKiemTras;
	}

}