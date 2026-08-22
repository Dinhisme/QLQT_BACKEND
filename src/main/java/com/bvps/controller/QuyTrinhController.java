package com.bvps.controller;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.bvps.dto.QuyTrinhSearch;
import com.bvps.model.NguoiDung;
import com.bvps.model.QuyTrinh;
import com.bvps.security.JwtService;
import com.bvps.service.NguoiDungService;
import com.bvps.service.QuyTrinhService;

import java.util.ArrayList;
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

	@GetMapping
	public ResponseEntity<List<QuyTrinhSearch>> findAll() {

		List<QuyTrinh> quyTrinhs = quyTrinhService.findAll();

		List<QuyTrinhSearch> quyTrinhSearchs = new ArrayList<>();

		for (QuyTrinh quyTrinh : quyTrinhs) {

			QuyTrinhSearch quyTrinhSearch = new QuyTrinhSearch();

			quyTrinhSearch.setId(quyTrinh.getId());
			quyTrinhSearch.setSo(quyTrinh.getSo());
			quyTrinhSearch.setTenQuyTrinh(quyTrinh.getTenQuyTrinh());
			quyTrinhSearch.setLoaiQuyTrinh(quyTrinh.getLoaiQuyTrinh());
			quyTrinhSearch.setNgayBanHanh(quyTrinh.getNgayBanHanh());
			quyTrinhSearch.setTenKhoaPhong(quyTrinh.getKhoaPhong().getTen());
			quyTrinhSearch.setPhamVi(quyTrinh.getPhamVi());
			quyTrinhSearch.setViTriLuu(quyTrinh.getViTriLuu());
			quyTrinhSearch.setDuongDan(quyTrinh.getDuongDan());
			quyTrinhSearch.setTrangThai(quyTrinh.getTrangThai());

			quyTrinhSearchs.add(quyTrinhSearch);
		}

		return ResponseEntity.ok(quyTrinhSearchs);
	}

	@GetMapping("/khoa-phong")
	public ResponseEntity<List<QuyTrinh>> findAllByKP(@RequestHeader("Authorization") String token) {

		String tokenRpl = token.replace("Bearer ", "");

		String username = authenticationService.extractUsername(tokenRpl);

		NguoiDung nguoiDung = nguoiDungService.findByTaiKhoan(username);

		return ResponseEntity.ok(quyTrinhService.findByKP(nguoiDung.getKhoaPhong().getId()));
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
}
