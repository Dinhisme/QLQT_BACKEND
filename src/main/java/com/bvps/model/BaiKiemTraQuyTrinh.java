package com.bvps.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "BAIKIEMTRA_QUYTRINH", uniqueConstraints = @UniqueConstraint(name = "UQ_BKT_QT", columnNames = {
		"baiKiemTraId", "quyTrinhId" }))
@NoArgsConstructor
@AllArgsConstructor
public class BaiKiemTraQuyTrinh {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Integer id;

	@Column(name = "thuTu")
	private Integer thuTu;

	// FK → BAIKIEMTRA
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "baiKiemTraId", nullable = false)
	@JsonIgnore
	private BaiKiemTra baiKiemTra;

	// FK → QUYTRINH
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "quyTrinhId", nullable = false)
	private QuyTrinh quyTrinh;

	@PrePersist
	public void prePersist() {
		if (thuTu == null)
			thuTu = 0;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getThuTu() {
		return thuTu;
	}

	public void setThuTu(Integer thuTu) {
		this.thuTu = thuTu;
	}

	public BaiKiemTra getBaiKiemTra() {
		return baiKiemTra;
	}

	public void setBaiKiemTra(BaiKiemTra baiKiemTra) {
		this.baiKiemTra = baiKiemTra;
	}

	public QuyTrinh getQuyTrinh() {
		return quyTrinh;
	}

	public void setQuyTrinh(QuyTrinh quyTrinh) {
		this.quyTrinh = quyTrinh;
	}

}
