package com.bvps.controller;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.bvps.model.QuyTrinh;
import com.bvps.service.QuyTrinhService;

import java.util.List;

@RestController
@RequestMapping("/api/quy-trinh")
@RequiredArgsConstructor
public class QuyTrinhController {

	@Autowired
	private QuyTrinhService quyTrinhService;

	@GetMapping
	public ResponseEntity<List<QuyTrinh>> findAll() {
		return ResponseEntity.ok(quyTrinhService.findAll());
	}

	@GetMapping("/{id}")
	public ResponseEntity<QuyTrinh> findById(@PathVariable Integer id) {
		return ResponseEntity.ok(quyTrinhService.findById(id));
	}

	@GetMapping("/bai-kiem-tra/{baiKiemTraId}")
	public ResponseEntity<List<QuyTrinh>> findByBaiKiemTraId(@PathVariable Integer baiKiemTraId) {
		return ResponseEntity.ok(quyTrinhService.findByBaiKiemTraId(baiKiemTraId));
	}

	@PostMapping
	public ResponseEntity<QuyTrinh> create(@RequestBody QuyTrinh quyTrinh) {
		return ResponseEntity.status(HttpStatus.CREATED).body(quyTrinhService.save(quyTrinh));
	}

	@PutMapping("/{id}")
	public ResponseEntity<QuyTrinh> update(@PathVariable Integer id, @RequestBody QuyTrinh quyTrinh) {
		return ResponseEntity.ok(quyTrinhService.update(id, quyTrinh));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Integer id) {
		quyTrinhService.delete(id);
		return ResponseEntity.noContent().build();
	}
}
