package com.bvps.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "KETQUA_CHITIET", uniqueConstraints = @UniqueConstraint(name = "UQ_KQ_CauHoi", columnNames = { "ketQuaId",
		"cauHoiId" }))

@NoArgsConstructor
@AllArgsConstructor
@Builder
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