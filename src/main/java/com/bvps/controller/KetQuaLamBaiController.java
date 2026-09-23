package com.bvps.controller;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.bvps.dto.ChinhSuaDiemRequest;
import com.bvps.model.KetQuaLamBai;
import com.bvps.model.NguoiDung;
import com.bvps.security.JwtService;
//import com.bvps.service.KetQuaChiTietService;
import com.bvps.service.KetQuaLamBaiService;
import com.bvps.service.NguoiDungService;


import java.util.List;


@RestController
@RequestMapping("/api/ket-qua")
@RequiredArgsConstructor
public class KetQuaLamBaiController {

	@Autowired
	private KetQuaLamBaiService ketQuaLamBaiService;

//	@Autowired
//	private KetQuaChiTietService ketQuaChiTietService;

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

	// Xem kết quả
	@GetMapping("/{ketQuaId}")
	public ResponseEntity<KetQuaLamBai> findById(@PathVariable Integer ketQuaId) {
		return ResponseEntity.ok(ketQuaLamBaiService.findById(ketQuaId));
	}

	// Duyệt kq
	@PatchMapping("/{ketQuaId}/duyet")
	public ResponseEntity<Void> duyet(@PathVariable Integer ketQuaId) {

		ketQuaLamBaiService.duyet(ketQuaId);

		return ResponseEntity.ok().build();
	}

	// Chinh sua diem
	@PatchMapping("/{ketQuaId}/chinh-sua-diem")
	public ResponseEntity<Void> chinhSuaDiem(@PathVariable Integer ketQuaId, @RequestBody ChinhSuaDiemRequest diemMoi) {

		ketQuaLamBaiService.chinhSuaDiem(ketQuaId, diemMoi.getDiemMoi());

		return ResponseEntity.ok().build();
	}

	// Tu choi kq
	@PatchMapping("/{ketQuaId}/tu-choi")
	public ResponseEntity<Void> tuChoi(@PathVariable Integer ketQuaId) {

		ketQuaLamBaiService.tuChoi(ketQuaId);

		return ResponseEntity.ok().build();
	}

	// Mở lai kq
	@PatchMapping("/{ketQuaId}/mo-lai")
	public ResponseEntity<Void> moLai(@PathVariable Integer ketQuaId) {

		ketQuaLamBaiService.moLai(ketQuaId);

		return ResponseEntity.ok().build();
	}
	
//	@GetMapping("/bai-lam/{baiKiemTraId}")
//	public ResponseEntity<BatDauResponse> getBaiDangLam(@PathVariable Integer baiKiemTraId,
//			@RequestHeader("Authorization") String token) {
//
//		String username = authenticationService.extractUsername(token.replace("Bearer ", ""));
//
//		NguoiDung nguoiDung = nguoiDungService.findByTaiKhoan(username);
//
//		KetQuaLamBai ketQua = ketQuaLamBaiService.findBaiDangLam(baiKiemTraId, nguoiDung.getId());
//
//		if (ketQua == null) {
//			return ResponseEntity.notFound().build();
//		}
//
//		BatDauResponse response = buildResponse(ketQua, nguoiDung);
//
//		return ResponseEntity.ok(response);
//	}

	
//	@GetMapping("/{ketQuaId}/chi-tiet")
//	public ResponseEntity<List<KetQuaChiTiet>> getChiTiet(@PathVariable Integer ketQuaId) {
//		return ResponseEntity.ok(ketQuaChiTietService.findByKetQuaId(ketQuaId));
//	}


//	@GetMapping("/{ketQuaId}/thong-ke")
//	public ResponseEntity<Map<String, Long>> getThongKe(@PathVariable Integer ketQuaId) {
//		long soDung = ketQuaChiTietService.countDung(ketQuaId);
//		long soSai = ketQuaChiTietService.countSai(ketQuaId);
//		return ResponseEntity.ok(Map.of("soCauDung", soDung, "soCauSai", soSai, "tongCau", soDung + soSai));
//	}

	// Danh sách theo người dùng / bài kiểm tra
//	@GetMapping("/nguoi-dung/{nguoiDungId}")
//	public ResponseEntity<List<KetQuaLamBai>> findByNguoiDung(@PathVariable Integer nguoiDungId) {
//		return ResponseEntity.ok(ketQuaLamBaiService.findByNguoiDungId(nguoiDungId));
//	}
//
//	@GetMapping("/bai-kiem-tra/{baiKiemTraId}")
//	public ResponseEntity<List<KetQuaLamBai>> findByBaiKiemTra(@PathVariable Integer baiKiemTraId) {
//		return ResponseEntity.ok(ketQuaLamBaiService.findByBaiKiemTraId(baiKiemTraId));
//	}
//
//	// Bảng điểm
//	@GetMapping("/bai-kiem-tra/{baiKiemTraId}/bang-diem")
//	public ResponseEntity<List<KetQuaLamBai>> getBangDiem(@PathVariable Integer baiKiemTraId) {
//		return ResponseEntity.ok(ketQuaLamBaiService.getBangDiem(baiKiemTraId));
//	}
//
//	@GetMapping("/bai-kiem-tra/{baiKiemTraId}/diem-trung-binh")
//	public ResponseEntity<Map<String, Double>> getDiemTrungBinh(@PathVariable Integer baiKiemTraId) {
//		Double avg = ketQuaLamBaiService.getAvgDiem(baiKiemTraId);
//		return ResponseEntity.ok(Map.of("diemTrungBinh", avg != null ? avg : 0.0));
//	}
}