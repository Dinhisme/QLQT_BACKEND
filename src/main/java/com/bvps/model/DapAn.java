package com.bvps.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "DAPAN")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class DapAn {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Integer id;

	@Column(name = "noiDung", nullable = false)
	private String noiDung;

	@Column(name = "thuTu")
	private Integer thuTu;

	// FK → CAUHOI
	@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "cauHoiId", nullable = false)
	private CauHoi cauHoi;

	@JsonIgnore
	@OneToMany(mappedBy = "dapAnChon", fetch = FetchType.LAZY)
	private List<KetQuaChiTiet> ketQuaChiTiets;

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

	public String getNoiDung() {
		return noiDung;
	}

	public void setNoiDung(String noiDung) {
		this.noiDung = noiDung;
	}

	public Integer getThuTu() {
		return thuTu;
	}

	public void setThuTu(Integer thuTu) {
		this.thuTu = thuTu;
	}

	public CauHoi getCauHoi() {
		return cauHoi;
	}

	public void setCauHoi(CauHoi cauHoi) {
		this.cauHoi = cauHoi;
	}

	public List<KetQuaChiTiet> getKetQuaChiTiets() {
		return ketQuaChiTiets;
	}

	public void setKetQuaChiTiets(List<KetQuaChiTiet> ketQuaChiTiets) {
		this.ketQuaChiTiets = ketQuaChiTiets;
	}

}