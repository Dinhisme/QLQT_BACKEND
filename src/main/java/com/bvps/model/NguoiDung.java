package com.bvps.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "NGUOIDUNG")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NguoiDung {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Integer id;

	@Column(name = "hoTen", length = 200)
	private String hoTen;

	@Column(name = "taiKhoan", length = 200)
	private String taiKhoan;

	@Column(name = "matKhau", length = 200)
	private String matKhau;

	@Column(name = "role", length = 200)
	private String role;

	@Column(name = "xoa")
	private Integer xoa;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "khoaPhongId", referencedColumnName = "id")
	private KhoaPhong khoaPhong;

//	@JsonIgnore
	@OneToMany(mappedBy = "nguoiDung", fetch = FetchType.LAZY)
	private List<KetQuaLamBai> ketQuaLamBais;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getHoTen() {
		return hoTen;
	}

	public void setHoTen(String hoTen) {
		this.hoTen = hoTen;
	}

	public String getTaiKhoan() {
		return taiKhoan;
	}

	public void setTaiKhoan(String taiKhoan) {
		this.taiKhoan = taiKhoan;
	}

	public String getMatKhau() {
		return matKhau;
	}

	public void setMatKhau(String matKhau) {
		this.matKhau = matKhau;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public Integer getXoa() {
		return xoa;
	}

	public void setXoa(Integer xoa) {
		this.xoa = xoa;
	}

	public KhoaPhong getKhoaPhong() {
		return khoaPhong;
	}

	public void setKhoaPhong(KhoaPhong khoaPhong) {
		this.khoaPhong = khoaPhong;
	}

	public List<KetQuaLamBai> getKetQuaLamBais() {
		return ketQuaLamBais;
	}

	public void setKetQuaLamBais(List<KetQuaLamBai> ketQuaLamBais) {
		this.ketQuaLamBais = ketQuaLamBais;
	}

}