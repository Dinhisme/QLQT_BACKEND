package com.bvps.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "BAIKIEMTRA_KHOAPHONG", uniqueConstraints = @UniqueConstraint(name = "UQ_BKT_KP", columnNames = {
		"baiKiemTraId", "khoaPhongId" }))
@NoArgsConstructor
@AllArgsConstructor
public class BaiKiemTraKhoaPhong {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Integer id;

	// FK → BAIKIEMTRA
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "baiKiemTraId", nullable = false)
	@JsonIgnore
	private BaiKiemTra baiKiemTra;

	// FK → KHOAPHONG
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "khoaPhongId", nullable = false)
	private KhoaPhong khoaPhong;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public BaiKiemTra getBaiKiemTra() {
		return baiKiemTra;
	}

	public void setBaiKiemTra(BaiKiemTra baiKiemTra) {
		this.baiKiemTra = baiKiemTra;
	}

	public KhoaPhong getKhoaPhong() {
		return khoaPhong;
	}

	public void setKhoaPhong(KhoaPhong khoaPhong) {
		this.khoaPhong = khoaPhong;
	}

}
