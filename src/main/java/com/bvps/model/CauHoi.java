package com.bvps.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "CAUHOI")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class CauHoi {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Integer id;

	@Column(name = "noiDung", nullable = false)
	private String noiDung;

	/**
	 * 'tracnghiem' | 'dungSai'
	 */
	@Column(name = "loaiCauHoi", nullable = false, length = 20)
	private String loaiCauHoi;

	@Column(name = "thuTu")
	private Integer thuTu;

	
	//độ khó 
	@Column(name = "trangThai")
	private Integer trangThai;

	// FK → QUYTRINH
	@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "quyTrinhId", nullable = false)
	private QuyTrinh quyTrinh;

	// FK → DAPAN (đáp án đúng) — nullable vì set sau khi tạo xong các đáp án
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "dapAnDungId")
	private DapAn dapAnDung;

	// Danh sách tất cả đáp án của câu hỏi này
	@OneToMany(mappedBy = "cauHoi", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
	private List<DapAn> dapAns;

	@JsonIgnore
	@OneToMany(mappedBy = "cauHoi", fetch = FetchType.LAZY)
	private List<KetQuaChiTiet> ketQuaChiTiets;

	@PrePersist
	public void prePersist() {
		if (thuTu == null)
			thuTu = 0;
		if (trangThai == null)
			trangThai = 1;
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

	public String getLoaiCauHoi() {
		return loaiCauHoi;
	}

	public void setLoaiCauHoi(String loaiCauHoi) {
		this.loaiCauHoi = loaiCauHoi;
	}

	public Integer getThuTu() {
		return thuTu;
	}

	public void setThuTu(Integer thuTu) {
		this.thuTu = thuTu;
	}

	public Integer getTrangThai() {
		return trangThai;
	}

	public void setTrangThai(Integer trangThai) {
		this.trangThai = trangThai;
	}

	public QuyTrinh getQuyTrinh() {
		return quyTrinh;
	}

	public void setQuyTrinh(QuyTrinh quyTrinh) {
		this.quyTrinh = quyTrinh;
	}
	
	public Integer getQuyTrinhGetId() {
		return quyTrinh.getId();
	}

	public String getQuyTrinhGetSo() {
		return quyTrinh.getSo();
	}
	
	public String getQuyTrinhGetTen() {
		return quyTrinh.getTenQuyTrinh();
	}
	
	public DapAn getDapAnDung() {
		return dapAnDung;
	}

	public void setDapAnDung(DapAn dapAnDung) {
		this.dapAnDung = dapAnDung;
	}

	public List<DapAn> getDapAns() {
		return dapAns;
	}

	public void setDapAns(List<DapAn> dapAns) {
		this.dapAns = dapAns;
	}

	public List<KetQuaChiTiet> getKetQuaChiTiets() {
		return ketQuaChiTiets;
	}

	public void setKetQuaChiTiets(List<KetQuaChiTiet> ketQuaChiTiets) {
		this.ketQuaChiTiets = ketQuaChiTiets;
	}

}