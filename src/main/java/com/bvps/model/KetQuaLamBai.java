package com.bvps.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "KETQUA_LAMBAI")
public class KetQuaLamBai {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Integer id;

	@Column(name = "thoiGianConLai")
	private Integer thoiGianConLai;

	@Column(name = "thoiGianBat", nullable = false)
	private LocalDateTime thoiGianBat;

	/** NULL = chưa nộp */
	@Column(name = "thoiGianNop")
	private LocalDateTime thoiGianNop;

	/** NULL = chưa chấm */
	@Column(name = "tongDiem")
	private Integer tongDiem;

	/**
	 * 0: đang làm | 1: đã nộp | 2: đã chấm | 3: đã từ chối
	 */
	@Column(name = "trangThai")
	private Integer trangThai;

	// FK → BAIKIEMTRA
	@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "baiKiemTraId", nullable = false)
	private BaiKiemTra baiKiemTra;

	// FK → NGUOIDUNG
	@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "nguoiDungId", nullable = false)
	private NguoiDung nguoiDung;

	@OneToMany(mappedBy = "ketQua", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<KetQuaChiTiet> ketQuaChiTiets;

	// ── Bắt buộc có no-args constructor cho JPA ──
	public KetQuaLamBai() {
	}

	// ── All-args constructor dùng nội bộ bởi Builder ──
	private KetQuaLamBai(Integer id, Integer thoiGianConLai, LocalDateTime thoiGianBat, LocalDateTime thoiGianNop,
			Integer tongDiem, Integer trangThai, BaiKiemTra baiKiemTra, NguoiDung nguoiDung,
			List<KetQuaChiTiet> ketQuaChiTiets) {
		this.id = id;
		this.thoiGianConLai = thoiGianConLai;
		this.thoiGianBat = thoiGianBat;
		this.thoiGianNop = thoiGianNop;
		this.tongDiem = tongDiem;
		this.trangThai = trangThai;
		this.baiKiemTra = baiKiemTra;
		this.nguoiDung = nguoiDung;
		this.ketQuaChiTiets = ketQuaChiTiets;
	}

	// STATIC BUILDER
	public static KetQuaLamBaiBuilder builder() {
		return new KetQuaLamBaiBuilder();
	}

	public static class KetQuaLamBaiBuilder {

		private Integer id;
		private Integer thoiGianConLai;
		private LocalDateTime thoiGianBat;
		private LocalDateTime thoiGianNop;
		private Integer tongDiem;
		private Integer trangThai;
		private BaiKiemTra baiKiemTra;
		private NguoiDung nguoiDung;
		private List<KetQuaChiTiet> ketQuaChiTiets;

		private KetQuaLamBaiBuilder() {
		}

		public KetQuaLamBaiBuilder id(Integer id) {
			this.id = id;
			return this;
		}

		public KetQuaLamBaiBuilder thoiGianConLai(Integer thoiGianConLai) {
			this.thoiGianConLai = thoiGianConLai;
			return this;
		}

		public KetQuaLamBaiBuilder thoiGianBat(LocalDateTime thoiGianBat) {
			this.thoiGianBat = thoiGianBat;
			return this;
		}

		public KetQuaLamBaiBuilder thoiGianNop(LocalDateTime thoiGianNop) {
			this.thoiGianNop = thoiGianNop;
			return this;
		}

		public KetQuaLamBaiBuilder tongDiem(Integer tongDiem) {
			this.tongDiem = tongDiem;
			return this;
		}

		public KetQuaLamBaiBuilder trangThai(Integer trangThai) {
			this.trangThai = trangThai;
			return this;
		}

		public KetQuaLamBaiBuilder baiKiemTra(BaiKiemTra baiKiemTra) {
			this.baiKiemTra = baiKiemTra;
			return this;
		}

		public KetQuaLamBaiBuilder nguoiDung(NguoiDung nguoiDung) {
			this.nguoiDung = nguoiDung;
			return this;
		}

		public KetQuaLamBaiBuilder ketQuaChiTiets(List<KetQuaChiTiet> ketQuaChiTiets) {
			this.ketQuaChiTiets = ketQuaChiTiets;
			return this;
		}

		public KetQuaLamBai build() {
			return new KetQuaLamBai(id, thoiGianConLai, thoiGianBat, thoiGianNop, tongDiem, trangThai, baiKiemTra,
					nguoiDung, ketQuaChiTiets);
		}
	}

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

	public Integer getThoiGianConLai() {
		return thoiGianConLai;
	}

	public void setThoiGianConLai(Integer thoiGianConLai) {
		this.thoiGianConLai = thoiGianConLai;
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
		if (tongDiem == null) {
			tongDiem = 0;
		}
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

	public String getTenBaiKiemTra() {
		return baiKiemTra.getTenBaiKiem();
	}

	public Integer getTongSoCauHoi() {
		int tongSoCauHoi = 0;
		for (BaiKiemTraQuyTrinh item : baiKiemTra.getBaiKiemTraQuyTrinhs()) {

			QuyTrinh quyTrinh = item.getQuyTrinh();

			tongSoCauHoi = tongSoCauHoi + quyTrinh.getCauHois().size();
		}

		return tongSoCauHoi;
	}

	public Integer getThoiGianLamBai() {
		return baiKiemTra.getThoiGianLamBai();
	}

	public void setBaiKiemTra(BaiKiemTra baiKiemTra) {
		this.baiKiemTra = baiKiemTra;
	}

	public NguoiDung getNguoiDung() {
		return nguoiDung;
	}

	public String getTenNguoiThi() {
		return nguoiDung.getHoTen();
	}

	public String getKhoaPhongNguoiThi() {
		return nguoiDung.getKhoaPhong().getTen();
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