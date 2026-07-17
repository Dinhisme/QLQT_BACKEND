package com.bvps.controller;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.bvps.dto.CauHoiRequest;
import com.bvps.model.CauHoi;
import com.bvps.model.DapAn;
import com.bvps.service.CauHoiService;
import com.bvps.service.QuyTrinhService;

import java.util.List;

@RestController
@RequestMapping("/api/cau-hoi")
@RequiredArgsConstructor
public class CauHoiController {

	@Autowired
	private CauHoiService cauHoiService;

	@Autowired
	private QuyTrinhService quyTrinhService;

	@GetMapping
	public ResponseEntity<List<CauHoi>> findAll() {
		return ResponseEntity.ok(cauHoiService.findAll());
	}

	@GetMapping("/{id}")
	public ResponseEntity<CauHoi> findById(@PathVariable Integer id) {
		return ResponseEntity.ok(cauHoiService.findById(id));
	}

	@GetMapping("/quy-trinh/{quyTrinhId}")
	public ResponseEntity<List<CauHoi>> findByQuyTrinhId(@PathVariable Integer quyTrinhId) {
		return ResponseEntity.ok(cauHoiService.findByQuyTrinhId(quyTrinhId));
	}

	@GetMapping("/bai-kiem-tra/{baiKiemTraId}")
	public ResponseEntity<List<CauHoi>> findByBaiKiemTraId(@PathVariable Integer baiKiemTraId) {
		return ResponseEntity.ok(cauHoiService.findByBaiKiemTraId(baiKiemTraId));
	}

	@PostMapping
	public ResponseEntity<CauHoi> create(@RequestBody CauHoiRequest request) {
		// Map DTO → entity, load QuyTrinh thật từ DB
		CauHoi cauHoi = new CauHoi();
		cauHoi.setNoiDung(request.getNoiDung());
		cauHoi.setLoaiCauHoi(request.getLoaiCauHoi());
		cauHoi.setThuTu(request.getThuTu() != null ? request.getThuTu() : 0);
		cauHoi.setTrangThai(request.getTrangThai() != null ? request.getTrangThai() : 1);
		cauHoi.setQuyTrinh(quyTrinhService.findById(request.getQuyTrinhId()));

		// Map danh sách đáp án DTO → entity
		List<DapAn> dapAns = request.getDapAns().stream().map(d -> {
			DapAn da = new DapAn();
			da.setNoiDung(d.getNoiDung());
			da.setThuTu(d.getThuTu() != null ? d.getThuTu() : 0);
			return da;
		}).toList();

		CauHoi saved = cauHoiService.saveWithDapAn(cauHoi, dapAns, request.getIndexDapAnDung());
		return ResponseEntity.status(HttpStatus.CREATED).body(saved);
	}

	@PutMapping("/{id}")
	public ResponseEntity<CauHoi> update(@PathVariable Integer id, @RequestBody CauHoi cauHoi) {
		return ResponseEntity.ok(cauHoiService.update(id, cauHoi));
	}

	@PatchMapping("/{cauHoiId}/dap-an-dung/{dapAnId}")
	public ResponseEntity<CauHoi> setDapAnDung(@PathVariable Integer cauHoiId, @PathVariable Integer dapAnId) {
		return ResponseEntity.ok(cauHoiService.setDapAnDung(cauHoiId, dapAnId));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Integer id) {
		cauHoiService.delete(id);
		return ResponseEntity.noContent().build();
	}
}
