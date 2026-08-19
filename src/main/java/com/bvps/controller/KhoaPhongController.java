package com.bvps.controller;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.bvps.dto.BaiKiemTraResponse;
import com.bvps.dto.KhoaPhongResponse;
import com.bvps.model.BaiKiemTraKhoaPhong;
import com.bvps.model.KhoaPhong;
import com.bvps.model.QuyTrinh;
import com.bvps.service.KhoaPhongService;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/khoa-phong")
@RequiredArgsConstructor
public class KhoaPhongController {

	@Autowired
	private KhoaPhongService khoaPhongService;

	@GetMapping
	public ResponseEntity<List<KhoaPhongResponse>> findAll(@RequestParam(required = false) String ten) {

		List<KhoaPhongResponse> khoaPhongResponses = new ArrayList<>();

		List<KhoaPhong> khoaPhongs = khoaPhongService.findAll();

		for (KhoaPhong khoaPhong : khoaPhongs) {

			KhoaPhongResponse khoaPhongResponse = new KhoaPhongResponse();

			khoaPhongResponse.setId(khoaPhong.getId());
			khoaPhongResponse.setTen(khoaPhong.getTen());
			khoaPhongResponse.setTotalNguoiDungs(khoaPhong.getNguoiDungs().size());

			List<String> baiKiemTraResponses = new ArrayList<>();

			for (BaiKiemTraKhoaPhong baiKiemTraKhoaPhong : khoaPhong.getBaiKiemTraKhoaPhongs()) {

				baiKiemTraResponses.add(baiKiemTraKhoaPhong.getBaiKiemTra().getTenBaiKiem());
			}

			khoaPhongResponse.setBaiKiemTraResponses(baiKiemTraResponses);

			khoaPhongResponses.add(khoaPhongResponse);

		}

		return ResponseEntity.ok(khoaPhongResponses);
	}

	@GetMapping("/{id}")
	public ResponseEntity<KhoaPhong> findById(@PathVariable String id) {
		return ResponseEntity.ok(khoaPhongService.findById(id));
	}

	@PostMapping
	public ResponseEntity<KhoaPhong> create(@RequestBody KhoaPhong khoaPhong) {
		return ResponseEntity.status(HttpStatus.CREATED).body(khoaPhongService.save(khoaPhong));
	}

	@PutMapping("/{id}")
	public ResponseEntity<KhoaPhong> update(@PathVariable String id, @RequestBody KhoaPhong khoaPhong) {
		return ResponseEntity.ok(khoaPhongService.update(id, khoaPhong));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> delete(@PathVariable String id) {

		KhoaPhong existing = khoaPhongService.findById(id);

		if (existing == null) {
			return ResponseEntity.notFound().build();
		}

		// Kiểm tra có người dùng hay không
		if (existing.getNguoiDungs() != null && !existing.getNguoiDungs().isEmpty()) {

			return ResponseEntity.badRequest()
					.body("Không thể xóa Khoa Phòng. Vui lòng di chuyển các người dùng thuộc khoa phòng này trước!.");
		}

		// Kiểm tra có khoa phòng hay không
		if (existing.getBaiKiemTraKhoaPhongs() != null && !existing.getBaiKiemTraKhoaPhongs().isEmpty()) {

			return ResponseEntity.badRequest()
					.body("Không thể xóa Khoa Phòng. Vui lòng di chuyển các Bài Kiểm tra ra Khoa Phòng này trước!.");
		}

		khoaPhongService.delete(id);
		return ResponseEntity.noContent().build();
	}
}
