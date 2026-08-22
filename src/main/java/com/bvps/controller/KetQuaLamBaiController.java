package com.bvps.controller;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.bvps.dto.BatDauRequest;
import com.bvps.dto.BatDauResponse;
import com.bvps.dto.BatDauResponse.CauHoiResponse;
import com.bvps.dto.BatDauResponse.DapAnResponse;
import com.bvps.dto.TraLoiRequest;
import com.bvps.model.BaiKiemTra;
import com.bvps.model.BaiKiemTraQuyTrinh;
import com.bvps.model.CauHoi;
import com.bvps.model.DapAn;
import com.bvps.model.KetQuaChiTiet;
import com.bvps.model.KetQuaLamBai;
import com.bvps.model.NguoiDung;
import com.bvps.model.QuyTrinh;
import com.bvps.security.JwtService;
import com.bvps.service.KetQuaChiTietService;
import com.bvps.service.KetQuaLamBaiService;
import com.bvps.service.NguoiDungService;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/ket-qua")
@RequiredArgsConstructor
public class KetQuaLamBaiController {

	@Autowired
	private KetQuaLamBaiService ketQuaLamBaiService;

	@Autowired
	private KetQuaChiTietService ketQuaChiTietService;

	@Autowired
	private JwtService authenticationService;

	@Autowired
	private NguoiDungService nguoiDungService;

	@GetMapping
	public ResponseEntity<List<KetQuaLamBai>> getAll(@RequestHeader("Authorization") String token) {

		String username = authenticationService.extractUsername(token.replace("Bearer ", ""));

		NguoiDung nguoiDung = nguoiDungService.findByTaiKhoan(username);
		
		return ResponseEntity.ok(ketQuaLamBaiService.findByKhoaPhongId(nguoiDung.getKhoaPhong().getId()));
	}

	@GetMapping("/bai-lam/{baiKiemTraId}")
	public ResponseEntity<BatDauResponse> getBaiDangLam(@PathVariable Integer baiKiemTraId,
			@RequestHeader("Authorization") String token) {

		String username = authenticationService.extractUsername(token.replace("Bearer ", ""));

		NguoiDung nguoiDung = nguoiDungService.findByTaiKhoan(username);

		KetQuaLamBai ketQua = ketQuaLamBaiService.findBaiDangLam(baiKiemTraId, nguoiDung.getId());

		if (ketQua == null) {
			return ResponseEntity.notFound().build();
		}

		BatDauResponse response = buildResponse(ketQua, nguoiDung);

		return ResponseEntity.ok(response);
	}

	// ─── Bắt đầu làm bài
	@PostMapping("/bat-dau")
	public ResponseEntity<BatDauResponse> batDau(@RequestBody BatDauRequest request,
			@RequestHeader("Authorization") String token) {

		// 1. Xác định người dùng từ JWT
		String username = authenticationService.extractUsername(token.replace("Bearer ", ""));
		NguoiDung nguoiDung = nguoiDungService.findByTaiKhoan(username);

		// 2. Tạo phiên thi (ghi DB) → trả về KetQuaLamBai đã có
		// baiKiemTra và cauHois được fetch cùng (service lo phần này)
		KetQuaLamBai ketQua = ketQuaLamBaiService.batDauLamBai(request.getBaiKiemTraId(), nguoiDung.getId());

		// 3. Map sang BatDauResponse
		BatDauResponse response = buildResponse(ketQua, nguoiDung);

		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	// Helper – map entity → DTO
	private BatDauResponse buildResponse(KetQuaLamBai ketQua, NguoiDung nguoiDung) {

		BaiKiemTra baiKiemTra = ketQua.getBaiKiemTra();

		BatDauResponse res = new BatDauResponse();

		// ==========================
		// PHIÊN THI
		// ==========================
		res.setKetQuaLamBaiId(ketQua.getId());
		res.setThoiGianBat(ketQua.getThoiGianBat());

		// ==========================
		// BÀI KIỂM TRA
		// ==========================
		res.setBaiKiemTraId(baiKiemTra.getId());
		res.setTenBaiKiemTra(baiKiemTra.getTenBaiKiem());
		res.setThoiGianPhut(baiKiemTra.getThoiGianLamBai());

		// ==========================
		// LẤY DANH SÁCH CÂU HỎI
		// ==========================
		List<CauHoi> cauHois = new ArrayList<>();

		for (BaiKiemTraQuyTrinh item : baiKiemTra.getBaiKiemTraQuyTrinhs()) {

			QuyTrinh quyTrinh = item.getQuyTrinh();

			if (quyTrinh.getCauHois() != null) {
				cauHois.addAll(quyTrinh.getCauHois());
			}
		}

		// ==========================
		// TRỘN CÂU HỎI
		// ==========================
		if (baiKiemTra.getTronCauHoi() != null && baiKiemTra.getTronCauHoi() == 1) {

			Collections.shuffle(cauHois);
		}

		res.setTongSoCau(cauHois.size());

		// ==========================
		// NGƯỜI THI
		// ==========================
		res.setHoTenNguoiThi(nguoiDung.getHoTen());

		res.setTenKhoaPhong(nguoiDung.getKhoaPhong() != null ? nguoiDung.getKhoaPhong().getTen() : null);

		// ==========================
		// MAP CÂU HỎI + ĐÁP ÁN
		// ==========================

		List<KetQuaChiTiet> chiTiets = ketQuaChiTietService.findByKetQuaId(ketQua.getId());

		List<CauHoiResponse> cauHoiResponses = cauHois.stream().map(cauHoi -> {

			CauHoiResponse response = mapCauHoi(cauHoi, baiKiemTra.getTronCauHoi());

			chiTiets.stream().filter(ct -> ct.getCauHoi().getId().equals(cauHoi.getId())).findFirst().ifPresent(ct -> {

				if (ct.getDapAnChon() != null) {
					response.setDapAnChonId(ct.getDapAnChon().getId());
				}
			});

			return response;

		}).collect(Collectors.toList());

		res.setCauHois(cauHoiResponses);

		return res;
	}

	/**
	 * Map CauHoi entity → CauHoiResponse Chỉ trả về id + noiDung + chuDe + doKho +
	 * danh sách đáp án (id + noiDung). KHÔNG trả về laDapAnDung để tránh lộ đáp án
	 * đúng cho client.
	 */
	private CauHoiResponse mapCauHoi(CauHoi cauHoi, Integer tronCauHoi) {

		CauHoiResponse ch = new CauHoiResponse();

		ch.setId(cauHoi.getId());
		ch.setNoiDung(cauHoi.getNoiDung());

		// ==========================
		// ĐỘ KHÓ
		// ==========================
		String doKho = "";

		switch (cauHoi.getTrangThai()) {

		case 0:
			doKho = "Dễ";
			break;

		case 1:
			doKho = "Trung bình";
			break;

		case 2:
			doKho = "Khó";
			break;

		default:
			break;
		}

		ch.setChuDe(cauHoi.getLoaiCauHoi());
		ch.setDoKho(doKho);

		// LẤY ĐÁP ÁN
		List<DapAn> dapAns = new ArrayList<>(cauHoi.getDapAns());

		// TRỘN ĐÁP ÁN
		// tronCauHoi = 1
		if (tronCauHoi != null && tronCauHoi == 1) {
			Collections.shuffle(dapAns);
		}

		// ==========================
		// MAP ĐÁP ÁN
		// ==========================
		List<DapAnResponse> dapAnResponses = dapAns.stream().map(this::mapDapAn).collect(Collectors.toList());

		ch.setDapAns(dapAnResponses);

		return ch;
	}

	/**
	 * Map DapAn entity → DapAnResponse CHỈ trả về id + noiDung, bỏ qua laDapAnDung.
	 */
	private DapAnResponse mapDapAn(DapAn dapAn) {
		DapAnResponse da = new DapAnResponse();
		da.setId(dapAn.getId());
		da.setNoiDung(dapAn.getNoiDung());
		return da;
	}

	// ─── Trả lời câu hỏi
	@PatchMapping("/{ketQuaId}/tra-loi")
	public ResponseEntity<Void> traLoi(@PathVariable Integer ketQuaId, @RequestBody TraLoiRequest request) {
		ketQuaLamBaiService.traLoi(ketQuaId, request.getCauHoiId(), request.getDapAnChonId());
		return ResponseEntity.ok().build();
	}

	// ─── Nộp bài
	@PostMapping("/{ketQuaId}/nop-bai")
	public ResponseEntity<KetQuaLamBai> nopBai(@PathVariable Integer ketQuaId) {

		ketQuaLamBaiService.nopBai(ketQuaId);

		return ResponseEntity.ok().build();
	}

	// ─── Xem kết quả
	@GetMapping("/{ketQuaId}")
	public ResponseEntity<KetQuaLamBai> findById(@PathVariable Integer ketQuaId) {
		return ResponseEntity.ok(ketQuaLamBaiService.findById(ketQuaId));
	}

	@GetMapping("/{ketQuaId}/chi-tiet")
	public ResponseEntity<List<KetQuaChiTiet>> getChiTiet(@PathVariable Integer ketQuaId) {
		return ResponseEntity.ok(ketQuaChiTietService.findByKetQuaId(ketQuaId));
	}

	@GetMapping("/{ketQuaId}/thong-ke")
	public ResponseEntity<Map<String, Long>> getThongKe(@PathVariable Integer ketQuaId) {
		long soDung = ketQuaChiTietService.countDung(ketQuaId);
		long soSai = ketQuaChiTietService.countSai(ketQuaId);
		return ResponseEntity.ok(Map.of("soCauDung", soDung, "soCauSai", soSai, "tongCau", soDung + soSai));
	}

	// ─── Danh sách theo người dùng / bài kiểm tra
	@GetMapping("/nguoi-dung/{nguoiDungId}")
	public ResponseEntity<List<KetQuaLamBai>> findByNguoiDung(@PathVariable Integer nguoiDungId) {
		return ResponseEntity.ok(ketQuaLamBaiService.findByNguoiDungId(nguoiDungId));
	}

	@GetMapping("/bai-kiem-tra/{baiKiemTraId}")
	public ResponseEntity<List<KetQuaLamBai>> findByBaiKiemTra(@PathVariable Integer baiKiemTraId) {
		return ResponseEntity.ok(ketQuaLamBaiService.findByBaiKiemTraId(baiKiemTraId));
	}

	// ─── Bảng điểm
	@GetMapping("/bai-kiem-tra/{baiKiemTraId}/bang-diem")
	public ResponseEntity<List<KetQuaLamBai>> getBangDiem(@PathVariable Integer baiKiemTraId) {
		return ResponseEntity.ok(ketQuaLamBaiService.getBangDiem(baiKiemTraId));
	}

	@GetMapping("/bai-kiem-tra/{baiKiemTraId}/diem-trung-binh")
	public ResponseEntity<Map<String, Double>> getDiemTrungBinh(@PathVariable Integer baiKiemTraId) {
		Double avg = ketQuaLamBaiService.getAvgDiem(baiKiemTraId);
		return ResponseEntity.ok(Map.of("diemTrungBinh", avg != null ? avg : 0.0));
	}
}