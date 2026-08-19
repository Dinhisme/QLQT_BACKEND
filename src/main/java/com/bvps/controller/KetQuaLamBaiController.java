 package com.bvps.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.bvps.dto.BatDauRequest;
import com.bvps.dto.TraLoiRequest;
import com.bvps.model.KetQuaChiTiet;
import com.bvps.model.KetQuaLamBai;
import com.bvps.service.KetQuaChiTietService;
import com.bvps.service.KetQuaLamBaiService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/ket-qua")
@RequiredArgsConstructor
public class KetQuaLamBaiController {

	private KetQuaLamBaiService ketQuaLamBaiService;
	private KetQuaChiTietService ketQuaChiTietService;

	// ─── Bắt đầu làm bài ────────────────────────────────────────────────────

	@PostMapping("/bat-dau")
	public ResponseEntity<KetQuaLamBai> batDau(@RequestBody BatDauRequest request) {
		KetQuaLamBai ketQua = ketQuaLamBaiService.batDauLamBai(request.getBaiKiemTraId(), request.getNguoiDungId());
		return ResponseEntity.status(HttpStatus.CREATED).body(ketQua);
	}

	// ─── Trả lời câu hỏi ────────────────────────────────────────────────────

	@PatchMapping("/{ketQuaId}/tra-loi")
	public ResponseEntity<Void> traLoi(@PathVariable Integer ketQuaId, @RequestBody TraLoiRequest request) {
		ketQuaLamBaiService.traLoi(ketQuaId, request.getCauHoiId(), request.getDapAnChonId());
		return ResponseEntity.ok().build();
	}

	// ─── Nộp bài ─────────────────────────────────────────────────────────────

	@PostMapping("/{ketQuaId}/nop-bai")
	public ResponseEntity<KetQuaLamBai> nopBai(@PathVariable Integer ketQuaId) {
		return ResponseEntity.ok(ketQuaLamBaiService.nopBai(ketQuaId));
	}

	// ─── Xem kết quả ─────────────────────────────────────────────────────────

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

	// ─── Danh sách theo người dùng / bài kiểm tra ────────────────────────────

	@GetMapping("/nguoi-dung/{nguoiDungId}")
	public ResponseEntity<List<KetQuaLamBai>> findByNguoiDung(@PathVariable Integer nguoiDungId) {
		return ResponseEntity.ok(ketQuaLamBaiService.findByNguoiDungId(nguoiDungId));
	}

	@GetMapping("/bai-kiem-tra/{baiKiemTraId}")
	public ResponseEntity<List<KetQuaLamBai>> findByBaiKiemTra(@PathVariable Integer baiKiemTraId) {
		return ResponseEntity.ok(ketQuaLamBaiService.findByBaiKiemTraId(baiKiemTraId));
	}

	// ─── Bảng điểm ───────────────────────────────────────────────────────────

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