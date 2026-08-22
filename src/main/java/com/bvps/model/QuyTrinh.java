package com.bvps.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "QUYTRINH")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuyTrinh {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Integer id;

	@Column(name = "so")
	private String so;

	@Column(name = "tenQuyTrinh")
	private String tenQuyTrinh;

	@Column(name = "ngayBanHanh")
	private LocalDate ngayBanHanh;

	@Column(name = "ngayTao")
	private LocalDateTime ngayTao;

	@Column(name = "loaiQuyTrinh")
	private String loaiQuyTrinh;

	@Column(name = "phamVi")
	private String phamVi;

	@Column(name = "viTriLuu")
	private String viTriLuu;

	@Column(name = "duongDan")
	private String duongDan;

	@Column(name = "trangThai")
	private Integer trangThai;

	@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "khoaPhongId", referencedColumnName = "id")
	private KhoaPhong khoaPhong;

	@OneToMany(mappedBy = "quyTrinh", fetch = FetchType.LAZY)
	private List<CauHoi> cauHois;

	@JsonIgnore
	@ManyToMany(mappedBy = "quyTrinh", fetch = FetchType.LAZY)
	private List<BaiKiemTraQuyTrinh> baiKiemTraQuyTrinhs;

	@PrePersist
	public void prePersist() {
		if (ngayTao == null)
			ngayTao = LocalDateTime.now();
		if (trangThai == null)
			trangThai = 1;
	}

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

	public LocalDate getNgayBanHanh() {
		return ngayBanHanh;
	}

	public void setNgayBanHanh(LocalDate ngayBanHanh) {
		this.ngayBanHanh = ngayBanHanh;
	}

	public LocalDateTime getNgayTao() {
		return ngayTao;
	}

	public void setNgayTao(LocalDateTime ngayTao) {
		this.ngayTao = ngayTao;
	}

	public String getLoaiQuyTrinh() {
		return loaiQuyTrinh;
	}

	public void setLoaiQuyTrinh(String loaiQuyTrinh) {
		this.loaiQuyTrinh = loaiQuyTrinh;
	}

	public String getPhamVi() {
		return phamVi;
	}

	public void setPhamVi(String phamVi) {
		this.phamVi = phamVi;
	}

	public String getViTriLuu() {
		return viTriLuu;
	}

	public void setViTriLuu(String viTriLuu) {
		this.viTriLuu = viTriLuu;
	}

	public Integer getTrangThai() {
		return trangThai;
	}

	public String getDuongDan() {
		return duongDan;
	}

	public void setDuongDan(String duongDan) {
		this.duongDan = duongDan;
	}

	public void setTrangThai(Integer trangThai) {
		this.trangThai = trangThai;
	}

	public KhoaPhong getKhoaPhong() {
		return khoaPhong;
	}

	public void setKhoaPhong(KhoaPhong khoaPhong) {
		this.khoaPhong = khoaPhong;
	}

	public List<CauHoi> getCauHois() {
		return cauHois;
	}

	public void setCauHois(List<CauHoi> cauHois) {
		this.cauHois = cauHois;
	}

	public List<BaiKiemTraQuyTrinh> getBaiKiemTraQuyTrinhs() {
		return baiKiemTraQuyTrinhs;
	}

	public void setBaiKiemTraQuyTrinhs(List<BaiKiemTraQuyTrinh> baiKiemTraQuyTrinhs) {
		this.baiKiemTraQuyTrinhs = baiKiemTraQuyTrinhs;
	}

}