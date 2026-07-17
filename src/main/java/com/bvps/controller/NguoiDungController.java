package com.bvps.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.bvps.model.NguoiDung;
import com.bvps.service.NguoiDungService;

import java.util.List;

@RestController
@RequestMapping("/api/nguoi-dung")
@RequiredArgsConstructor
public class NguoiDungController {

	private NguoiDungService nguoiDungService;

	@GetMapping
	public ResponseEntity<List<NguoiDung>> findAll(@RequestParam(required = false) String khoaPhongId,
			@RequestParam(required = false) String role, @RequestParam(defaultValue = "false") boolean activeOnly) {
		if (khoaPhongId != null) {
			return ResponseEntity.ok(nguoiDungService.findByKhoaPhong(khoaPhongId));
		}
		if (role != null) {
			return ResponseEntity.ok(nguoiDungService.findByRole(role));
		}
		if (activeOnly) {
			return ResponseEntity.ok(nguoiDungService.findAllActive());
		}
		return ResponseEntity.ok(nguoiDungService.findAll());
	}

	@GetMapping("/{id}")
	public ResponseEntity<NguoiDung> findById(@PathVariable Integer id) {
		return ResponseEntity.ok(nguoiDungService.findById(id));
	}

	@GetMapping("/tai-khoan/{taiKhoan}")
	public ResponseEntity<NguoiDung> findByTaiKhoan(@PathVariable String taiKhoan) {
		return ResponseEntity.ok(nguoiDungService.findByTaiKhoan(taiKhoan));
	}

	@PostMapping
	public ResponseEntity<NguoiDung> create(@RequestBody NguoiDung nguoiDung) {
		return ResponseEntity.status(HttpStatus.CREATED).body(nguoiDungService.save(nguoiDung));
	}

	@PutMapping("/{id}")
	public ResponseEntity<NguoiDung> update(@PathVariable Integer id, @RequestBody NguoiDung nguoiDung) {
		return ResponseEntity.ok(nguoiDungService.update(id, nguoiDung));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> softDelete(@PathVariable Integer id) {
		nguoiDungService.softDelete(id);
		return ResponseEntity.noContent().build();
	}
}