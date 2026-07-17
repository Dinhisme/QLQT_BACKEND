package com.bvps.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "KETQUA_LAMBAI")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KetQuaLamBai {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Integer id;

	@Column(name = "thoiGianBat", nullable = false)
	private LocalDateTime thoiGianBat;

	/** NULL = chưa nộp */
	@Column(name = "thoiGianNop")
	private LocalDateTime thoiGianNop;

	/** NULL = chưa chấm */
	@Column(name = "tongDiem")
	private Integer tongDiem;

	/**
	 * 0: đang làm | 1: đã nộp | 2: đã chấm
	 */
	@Column(name = "trangThai")
	private Integer trangThai;

	// FK → BAIKIEMTRA
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "baiKiemTraId", nullable = false)
	private BaiKiemTra baiKiemTra;

	// FK → NGUOIDUNG
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "nguoiDungId", nullable = false)
	private NguoiDung nguoiDung;

	@OneToMany(mappedBy = "ketQua", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<KetQuaChiTiet> ketQuaChiTiets;

	@PrePersist
	public void prePersist() {
		if (thoiGianBat == null)
			thoiGianBat = LocalDateTime.now();
		if (trangThai == null)
			trangThai = 0;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public LocalDateTime getThoiGianBat() {
		return thoiGianBat;
	}

	public void setThoiGianBat(LocalDateTime thoiGianBat) {
		this.thoiGianBat = thoiGianBat;
	}

	public LocalDateTime getThoiGianNop() {
		return thoiGianNop;
	}

	public void setThoiGianNop(LocalDateTime thoiGianNop) {
		this.thoiGianNop = thoiGianNop;
	}

	public Integer getTongDiem() {
		return tongDiem;
	}

	public void setTongDiem(Integer tongDiem) {
		this.tongDiem = tongDiem;
	}

	public Integer getTrangThai() {
		return trangThai;
	}

	public void setTrangThai(Integer trangThai) {
		this.trangThai = trangThai;
	}

	public BaiKiemTra getBaiKiemTra() {
		return baiKiemTra;
	}

	public void setBaiKiemTra(BaiKiemTra baiKiemTra) {
		this.baiKiemTra = baiKiemTra;
	}

	public NguoiDung getNguoiDung() {
		return nguoiDung;
	}

	public void setNguoiDung(NguoiDung nguoiDung) {
		this.nguoiDung = nguoiDung;
	}

	public List<KetQuaChiTiet> getKetQuaChiTiets() {
		return ketQuaChiTiets;
	}

	public void setKetQuaChiTiets(List<KetQuaChiTiet> ketQuaChiTiets) {
		this.ketQuaChiTiets = ketQuaChiTiets;
	}
	
	

}