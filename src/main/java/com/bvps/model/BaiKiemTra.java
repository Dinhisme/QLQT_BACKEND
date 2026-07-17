package com.bvps.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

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

	@OneToMany(mappedBy = "baiKiemTra", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<BaiKiemTraQuyTrinh> baiKiemTraQuyTrinhs;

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

	public void setTrangThai(Integer trangThai) {
		this.trangThai = trangThai;
	}

	public List<BaiKiemTraQuyTrinh> getBaiKiemTraQuyTrinhs() {
		return baiKiemTraQuyTrinhs;
	}

	public void setBaiKiemTraQuyTrinhs(List<BaiKiemTraQuyTrinh> baiKiemTraQuyTrinhs) {
		this.baiKiemTraQuyTrinhs = baiKiemTraQuyTrinhs;
	}

	public List<KetQuaLamBai> getKetQuaLamBais() {
		return ketQuaLamBais;
	}

	public void setKetQuaLamBais(List<KetQuaLamBai> ketQuaLamBais) {
		this.ketQuaLamBais = ketQuaLamBais;
	}

}