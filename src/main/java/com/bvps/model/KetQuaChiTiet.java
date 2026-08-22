package com.bvps.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "KETQUA_CHITIET", uniqueConstraints = @UniqueConstraint(name = "UQ_KQ_CauHoi", columnNames = { "ketQuaId",
		"cauHoiId" }))

public class KetQuaChiTiet {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Integer id;

	/**
	 * NULL = chưa chấm | true = đúng | false = sai
	 */
	@Column(name = "laDung")
	private Boolean laDung;

	// FK → KETQUA_LAMBAI

	@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "ketQuaId", nullable = false)
	private KetQuaLamBai ketQua;

	// FK → CAUHOI
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "cauHoiId", nullable = false)
	private CauHoi cauHoi;

	/**
	 * FK → DAPAN — NULL nếu người dùng bỏ qua câu hỏi
	 */
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "dapAnChonId")
	private DapAn dapAnChon;

	// ── No-args constructor bắt buộc cho JPA ──
	public KetQuaChiTiet() {
	}

	// ── All-args constructor dùng nội bộ bởi Builder ──
	private KetQuaChiTiet(Integer id, Boolean laDung, KetQuaLamBai ketQua, CauHoi cauHoi, DapAn dapAnChon) {
		this.id = id;
		this.laDung = laDung;
		this.ketQua = ketQua;
		this.cauHoi = cauHoi;
		this.dapAnChon = dapAnChon;
	}

	// ════════════════════════════════════════
	// STATIC BUILDER
	// ════════════════════════════════════════
	public static KetQuaChiTietBuilder builder() {
		return new KetQuaChiTietBuilder();
	}

	public static class KetQuaChiTietBuilder {

		private Integer id;
		private Boolean laDung;
		private KetQuaLamBai ketQua;
		private CauHoi cauHoi;
		private DapAn dapAnChon;

		private KetQuaChiTietBuilder() {
		}

		public KetQuaChiTietBuilder id(Integer id) {
			this.id = id;
			return this;
		}

		public KetQuaChiTietBuilder laDung(Boolean laDung) {
			this.laDung = laDung;
			return this;
		}

		public KetQuaChiTietBuilder ketQua(KetQuaLamBai ketQua) {
			this.ketQua = ketQua;
			return this;
		}

		public KetQuaChiTietBuilder cauHoi(CauHoi cauHoi) {
			this.cauHoi = cauHoi;
			return this;
		}

		public KetQuaChiTietBuilder dapAnChon(DapAn dapAnChon) {
			this.dapAnChon = dapAnChon;
			return this;
		}

		public KetQuaChiTiet build() {
			return new KetQuaChiTiet(id, laDung, ketQua, cauHoi, dapAnChon);
		}
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Boolean getLaDung() {
		return laDung;
	}

	public void setLaDung(Boolean laDung) {
		this.laDung = laDung;
	}

	public KetQuaLamBai getKetQua() {
		return ketQua;
	}

	public void setKetQua(KetQuaLamBai ketQua) {
		this.ketQua = ketQua;
	}

	public CauHoi getCauHoi() {
		return cauHoi;
	}

	public void setCauHoi(CauHoi cauHoi) {
		this.cauHoi = cauHoi;
	}

	public DapAn getDapAnChon() {
		return dapAnChon;
	}

	public void setDapAnChon(DapAn dapAnChon) {
		this.dapAnChon = dapAnChon;
	}

}