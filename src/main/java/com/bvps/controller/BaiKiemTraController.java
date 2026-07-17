package com.bvps.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.bvps.dto.AddQuyTrinhRequest;
import com.bvps.model.BaiKiemTra;
import com.bvps.model.QuyTrinh;
import com.bvps.service.BaiKiemTraService;
import com.bvps.service.QuyTrinhService;

import java.util.List;

@RestController
@RequestMapping("/api/bai-kiem-tra")
@RequiredArgsConstructor
public class BaiKiemTraController {

	private BaiKiemTraService baiKiemTraService;
	private QuyTrinhService quyTrinhService;

	@GetMapping
	public ResponseEntity<List<BaiKiemTra>> findAll() {
		return ResponseEntity.ok(baiKiemTraService.findAll());
	}

	@GetMapping("/{id}")
	public ResponseEntity<BaiKiemTra> findById(@PathVariable Integer id) {
		return ResponseEntity.ok(baiKiemTraService.findById(id));
	}

	@GetMapping("/{id}/quy-trinh")
	public ResponseEntity<List<QuyTrinh>> getQuyTrinhs(@PathVariable Integer id) {
		return ResponseEntity.ok(quyTrinhService.findByBaiKiemTraId(id));
	}

	@GetMapping("/chua-lam")
	public ResponseEntity<List<BaiKiemTra>> findChuaLam(@RequestParam Integer nguoiDungId) {
		return ResponseEntity.ok(baiKiemTraService.findChuaLamByNguoiDungId(nguoiDungId));
	}

	@PostMapping
	public ResponseEntity<BaiKiemTra> create(@RequestBody BaiKiemTra baiKiemTra) {
		return ResponseEntity.status(HttpStatus.CREATED).body(baiKiemTraService.save(baiKiemTra));
	}

	@PutMapping("/{id}")
	public ResponseEntity<BaiKiemTra> update(@PathVariable Integer id, @RequestBody BaiKiemTra baiKiemTra) {
		return ResponseEntity.ok(baiKiemTraService.update(id, baiKiemTra));
	}

	@PostMapping("/{id}/quy-trinh")
	public ResponseEntity<Void> addQuyTrinh(@PathVariable Integer id, @RequestBody AddQuyTrinhRequest request) {
		baiKiemTraService.addQuyTrinh(id, request.getQuyTrinhId(), request.getThuTu());
		return ResponseEntity.status(HttpStatus.CREATED).build();
	}

	@DeleteMapping("/{id}/quy-trinh/{quyTrinhId}")
	public ResponseEntity<Void> removeQuyTrinh(@PathVariable Integer id, @PathVariable Integer quyTrinhId) {
		baiKiemTraService.removeQuyTrinh(id, quyTrinhId);
		return ResponseEntity.noContent().build();
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Integer id) {
		baiKiemTraService.delete(id);
		return ResponseEntity.noContent().build();
	}
}