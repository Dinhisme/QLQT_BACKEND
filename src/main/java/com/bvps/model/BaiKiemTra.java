package com.bvps.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "BAIKIEMTRA")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BaiKiemTra {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Integer id;

	@Column(name = "tenBaiKiem", nullable = false)
	private String tenBaiKiem;

	@Column(name = "moTa")
	private String moTa;

	@Column(name = "ngayTao")
	private LocalDateTime ngayTao;

	@Column(name = "trangThai")
	private Integer trangThai;

	@Column(name = "tronCauHoi")
	private Integer tronCauHoi;

	@Column(name = "thoiGianBatDau")
	private LocalDateTime thoiGianBatDau;

	@Column(name = "thoiGianKetThuc")
	private LocalDateTime thoiGianKetThuc;

	@Column(name = "thoiGianLamBai")
	private Integer thoiGianLamBai;

	@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "khoaPhongId", referencedColumnName = "id")
	private KhoaPhong khoaPhong;

	@OneToMany(mappedBy = "baiKiemTra", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<BaiKiemTraQuyTrinh> baiKiemTraQuyTrinhs;

	@OneToMany(mappedBy = "baiKiemTra", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<BaiKiemTraKhoaPhong> baiKiemTraKhoaPhongs;

	@OneToMany(mappedBy = "baiKiemTra", fetch = FetchType.LAZY)
	private List<KetQuaLamBai> ketQuaLamBais;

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

	public String getTenBaiKiem() {
		return tenBaiKiem;
	}

	public void setTenBaiKiem(String tenBaiKiem) {
		this.tenBaiKiem = tenBaiKiem;
	}

	public String getMoTa() {
		return moTa;
	}

	public void setMoTa(String moTa) {
		this.moTa = moTa;
	}

	public LocalDateTime getNgayTao() {
		return ngayTao;
	}

	public void setNgayTao(LocalDateTime ngayTao) {
		this.ngayTao = ngayTao;
	}

	public Integer getTrangThai() {
		return trangThai;
	}

	public Integer getTronCauHoi() {
		return tronCauHoi;
	}

	public void setTronCauHoi(Integer tronCauHoi) {
		this.tronCauHoi = tronCauHoi;
	}

	public void setTrangThai(Integer trangThai) {
		this.trangThai = trangThai;
	}

	public LocalDateTime getThoiGianBatDau() {
		return thoiGianBatDau;
	}

	public void setThoiGianBatDau(LocalDateTime thoiGianBatDau) {
		this.thoiGianBatDau = thoiGianBatDau;
	}

	public LocalDateTime getThoiGianKetThuc() {
		return thoiGianKetThuc;
	}

	public void setThoiGianKetThuc(LocalDateTime thoiGianKetThuc) {
		this.thoiGianKetThuc = thoiGianKetThuc;
	}

	public Integer getThoiGianLamBai() {
		return thoiGianLamBai;
	}

	public void setThoiGianLamBai(Integer thoiGianLamBai) {
		this.thoiGianLamBai = thoiGianLamBai;
	}

	public List<BaiKiemTraQuyTrinh> getBaiKiemTraQuyTrinhs() {
		return baiKiemTraQuyTrinhs;
	}

	public void setBaiKiemTraQuyTrinhs(List<BaiKiemTraQuyTrinh> baiKiemTraQuyTrinhs) {
		this.baiKiemTraQuyTrinhs = baiKiemTraQuyTrinhs;
	}

	public List<BaiKiemTraKhoaPhong> getBaiKiemTraKhoaPhongs() {
		return baiKiemTraKhoaPhongs;
	}

	public void setBaiKiemTraKhoaPhongs(List<BaiKiemTraKhoaPhong> baiKiemTraKhoaPhongs) {
		this.baiKiemTraKhoaPhongs = baiKiemTraKhoaPhongs;
	}

	public List<KetQuaLamBai> getKetQuaLamBais() {
		return ketQuaLamBais;
	}

	public void setKetQuaLamBais(List<KetQuaLamBai> ketQuaLamBais) {
		this.ketQuaLamBais = ketQuaLamBais;
	}

	public KhoaPhong getKhoaPhong() {
		return khoaPhong;
	}

	public void setKhoaPhong(KhoaPhong khoaPhong) {
		this.khoaPhong = khoaPhong;
	}

}