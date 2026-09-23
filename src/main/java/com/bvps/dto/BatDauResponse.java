package com.bvps.dto;

import java.time.LocalDateTime;
import java.util.List;

public class BatDauResponse {
	private Integer ketQuaLamBaiId;

	/** Thời điểm bắt đầu thi (ISO-8601) */
	private LocalDateTime thoiGianBat;

	// ── Thông tin bài kiểm tra ──
	private Integer baiKiemTraId;

	/** Tên hiển thị trên header trang thi */
	private String tenBaiKiemTra;

	/** Thời gian làm bài tính bằng phút – dùng để đếm ngược */
	private Integer thoiGianPhut;

	private Integer thoiGianConLai;

	/** Tổng số câu hỏi – dùng cho thanh tiến độ */
	private Integer tongSoCau;

	/** Ngưỡng điểm đạt (%) – hiển thị ở sidebar "Điểm đạt: 80%" */
	private Integer diemDatPhanTram;

	// ── Thông tin người thi ──
	private String hoTenNguoiThi;
	private String tenKhoaPhong;

	// ── Danh sách câu hỏi
	/**
	 * Thứ tự câu hỏi đã được random (nếu có). Mỗi CauHoiResponse gồm: id, nội dung,
	 * chủ đề, độ khó, danh sách đáp án. KHÔNG chứa field "laDapAnDung" để tránh lộ
	 * đáp án.
	 */
	private List<CauHoiResponse> cauHois;

	// ══════════════════════════════════════════
	// INNER DTO – Câu hỏi
	// ══════════════════════════════════════════
	public static class CauHoiResponse {

		private Integer id;

		/** Nội dung câu hỏi – có thể chứa HTML (highlight keyword) */
		private String noiDung;

		/** Chủ đề / danh mục – hiển thị tag trên header câu hỏi */
		private String chuDe;

		/**
		 * Độ khó: "easy" | "medium" | "hard" Frontend map sang: 🟢 Dễ | ⚡ Trung bình |
		 * 🔴 Khó
		 */
		private String doKho;

		/** Danh sách đáp án (đã shuffle nếu cần) – KHÔNG có laDapAnDung */
		private List<DapAnResponse> dapAns;

		// Đáp án người dùng đã chọn
		private Integer dapAnChonId;

		public Integer getDapAnChonId() {
			return dapAnChonId;
		}

		public void setDapAnChonId(Integer dapAnChonId) {
			this.dapAnChonId = dapAnChonId;
		}

		// ── Getters & Setters ──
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

		public String getChuDe() {
			return chuDe;
		}

		public void setChuDe(String chuDe) {
			this.chuDe = chuDe;
		}

		public String getDoKho() {
			return doKho;
		}

		public void setDoKho(String doKho) {
			this.doKho = doKho;
		}

		public List<DapAnResponse> getDapAns() {
			return dapAns;
		}

		public void setDapAns(List<DapAnResponse> dapAns) {
			this.dapAns = dapAns;
		}
	}

	// ══════════════════════════════════════════
	// INNER DTO – Đáp án
	// ══════════════════════════════════════════
	public static class DapAnResponse {

		private Integer id;

		/** Nội dung đáp án (A / B / C / D) */
		private String noiDung;

		// ── Getters & Setters ──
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
	}

	// ══════════════════════════════════════════
	// GETTERS & SETTERS – BatDauResponse
	// ══════════════════════════════════════════
	public Integer getKetQuaLamBaiId() {
		return ketQuaLamBaiId;
	}

	public void setKetQuaLamBaiId(Integer ketQuaLamBaiId) {
		this.ketQuaLamBaiId = ketQuaLamBaiId;
	}

	public LocalDateTime getThoiGianBat() {
		return thoiGianBat;
	}

	public void setThoiGianBat(LocalDateTime thoiGianBat) {
		this.thoiGianBat = thoiGianBat;
	}

	public Integer getBaiKiemTraId() {
		return baiKiemTraId;
	}

	public void setBaiKiemTraId(Integer baiKiemTraId) {
		this.baiKiemTraId = baiKiemTraId;
	}

	public String getTenBaiKiemTra() {
		return tenBaiKiemTra;
	}

	public void setTenBaiKiemTra(String tenBaiKiemTra) {
		this.tenBaiKiemTra = tenBaiKiemTra;
	}

	public Integer getThoiGianPhut() {
		return thoiGianPhut;
	}

	public void setThoiGianPhut(Integer thoiGianPhut) {
		this.thoiGianPhut = thoiGianPhut;
	}

	public Integer getThoiGianConLai() {
		return thoiGianConLai;
	}

	public void setThoiGianConLai(Integer thoiGianConLai) {
		this.thoiGianConLai = thoiGianConLai;
	}

	public Integer getTongSoCau() {
		return tongSoCau;
	}

	public void setTongSoCau(Integer tongSoCau) {
		this.tongSoCau = tongSoCau;
	}

	public Integer getDiemDatPhanTram() {
		return diemDatPhanTram;
	}

	public void setDiemDatPhanTram(Integer diemDatPhanTram) {
		this.diemDatPhanTram = diemDatPhanTram;
	}

	public String getHoTenNguoiThi() {
		return hoTenNguoiThi;
	}

	public void setHoTenNguoiThi(String hoTenNguoiThi) {
		this.hoTenNguoiThi = hoTenNguoiThi;
	}

	public String getTenKhoaPhong() {
		return tenKhoaPhong;
	}

	public void setTenKhoaPhong(String tenKhoaPhong) {
		this.tenKhoaPhong = tenKhoaPhong;
	}

	public List<CauHoiResponse> getCauHois() {
		return cauHois;
	}

	public void setCauHois(List<CauHoiResponse> cauHois) {
		this.cauHois = cauHois;
	}
}
