package com.bvps.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.bvps.model.KhoaPhong;
import com.bvps.service.KhoaPhongService;

import java.util.List;

@RestController
@RequestMapping("/api/khoa-phong")
@RequiredArgsConstructor
public class KhoaPhongController {

	private KhoaPhongService khoaPhongService;

	@GetMapping
	public ResponseEntity<List<KhoaPhong>> findAll(@RequestParam(required = false) String ten) {
		if (ten != null && !ten.isBlank()) {
			return ResponseEntity.ok(khoaPhongService.search(ten));
		}
		return ResponseEntity.ok(khoaPhongService.findAll());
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
	public ResponseEntity<Void> delete(@PathVariable String id) {
		khoaPhongService.delete(id);
		return ResponseEntity.noContent().build();
	}
}
