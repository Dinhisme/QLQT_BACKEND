package com.bvps.controller;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.bvps.model.NguoiDung;
import com.bvps.model.QuyTrinh;
import com.bvps.security.JwtService;
import com.bvps.service.NguoiDungService;
import com.bvps.service.QuyTrinhService;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/quy-trinh")
@RequiredArgsConstructor
public class QuyTrinhController {

	@Autowired
	private QuyTrinhService quyTrinhService;

	@Autowired
	private JwtService authenticationService;

	@Autowired
	private NguoiDungService nguoiDungService;

	@GetMapping("/khoa-phong")
	public ResponseEntity<List<QuyTrinh>> findAllByKP(@RequestHeader("Authorization") String token) {

		String tokenRpl = token.replace("Bearer ", "");

		String username = authenticationService.extractUsername(tokenRpl);

		NguoiDung nguoiDung = nguoiDungService.findByTaiKhoan(username);

		List<QuyTrinh> quyTrinhs = quyTrinhService.findByKP(nguoiDung.getKhoaPhong().getId());

		Collections.reverse(quyTrinhs);

		return ResponseEntity.ok(quyTrinhs);
	}

	@PostMapping
	public ResponseEntity<QuyTrinh> create(@RequestBody QuyTrinh quyTrinh,
			@RequestHeader("Authorization") String token) {

		String tokenRpl = token.replace("Bearer ", "");

		String username = authenticationService.extractUsername(tokenRpl);

		NguoiDung nguoiDung = nguoiDungService.findByTaiKhoan(username);

		quyTrinh.setKhoaPhong(nguoiDung.getKhoaPhong());

		return ResponseEntity.status(HttpStatus.CREATED).body(quyTrinhService.save(quyTrinh));
	}

	@PutMapping("/{id}")
	public ResponseEntity<QuyTrinh> update(@PathVariable Integer id, @RequestBody QuyTrinh quyTrinh) {
		return ResponseEntity.ok(quyTrinhService.update(id, quyTrinh));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> delete(@PathVariable Integer id) {

		QuyTrinh existing = quyTrinhService.findById(id);

		if (existing == null) {
			return ResponseEntity.notFound().build();
		}

		// Kiểm tra còn câu hỏi hay không
		if (existing.getCauHois() != null && !existing.getCauHois().isEmpty()) {
			return ResponseEntity.badRequest().body("Không thể xóa quy trình. Vui lòng xóa hết câu hỏi trước.");
		}

		quyTrinhService.delete(id);

		return ResponseEntity.noContent().build();
	}

//	@GetMapping("/{id}")
//	public ResponseEntity<QuyTrinh> findById(@PathVariable Integer id) {
//		return ResponseEntity.ok(quyTrinhService.findById(id));
//	}

//	@GetMapping("/bai-kiem-tra/{baiKiemTraId}")
//	public ResponseEntity<List<QuyTrinh>> findByBaiKiemTraId(@PathVariable Integer baiKiemTraId) {
//		return ResponseEntity.ok(quyTrinhService.findByBaiKiemTraId(baiKiemTraId));
//	}
}
