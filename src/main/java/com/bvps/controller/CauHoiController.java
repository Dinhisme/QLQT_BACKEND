package com.bvps.controller;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.bvps.dto.CauHoiRequest;
import com.bvps.dto.CauHoiUpdateRequest;
import com.bvps.model.CauHoi;
import com.bvps.model.DapAn;
import com.bvps.model.NguoiDung;
import com.bvps.model.QuyTrinh;
import com.bvps.security.JwtService;
import com.bvps.service.CauHoiService;
import com.bvps.service.DapAnService;
import com.bvps.service.NguoiDungService;
import com.bvps.service.QuyTrinhService;

import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/api/cau-hoi")
@RequiredArgsConstructor
public class CauHoiController {

	@Autowired
	private CauHoiService cauHoiService;

	@Autowired
	private QuyTrinhService quyTrinhService;

	@Autowired
	private DapAnService dapAnService;

	@Autowired
	private JwtService authenticationService;

	@Autowired
	private NguoiDungService nguoiDungService;

	@GetMapping("/khoa-phong")
	public ResponseEntity<List<CauHoi>> findAllByKP(@RequestHeader("Authorization") String token) {

		String tokenRpl = token.replace("Bearer ", "");

		String username = authenticationService.extractUsername(tokenRpl);

		NguoiDung nguoiDung = nguoiDungService.findByTaiKhoan(username);

		return ResponseEntity.ok(cauHoiService.findByKP(nguoiDung.getKhoaPhong().getId()));
	}

	@PostMapping
	public ResponseEntity<CauHoi> create(@RequestBody CauHoiRequest request) {

		// Map DTO → entity, load QuyTrinh thật từ DB
		CauHoi cauHoi = new CauHoi();
		cauHoi.setNoiDung(request.getNoiDung());
		cauHoi.setLoaiCauHoi(request.getLoaiCauHoi());
		cauHoi.setThuTu(request.getThuTu());
		cauHoi.setTrangThai(request.getTrangThai());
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
	public ResponseEntity<CauHoi> update(@PathVariable Integer id, @RequestBody CauHoiUpdateRequest request) {

		// 1. Tìm câu hỏi hiện tại

		CauHoi existing = cauHoiService.findById(id);

		// 2. Cập nhật thông tin câu hỏi

		existing.setNoiDung(request.getNoiDung());
		existing.setLoaiCauHoi(request.getLoaiCauHoi());
		existing.setThuTu(request.getThuTu());
		existing.setTrangThai(request.getTrangThai());

		existing.setQuyTrinh(quyTrinhService.findById(request.getQuyTrinhId()));

		// 3. Cập nhật đáp án

		List<DapAn> dapAns = request.getDapAns().stream().map(d -> {

			DapAn da;

			// Có ID → cập nhật đáp án cũ
			if (d.getId() != null) {

				da = dapAnService.findById(d.getId());

				if (da == null) {
					throw new IllegalArgumentException("Không tìm thấy đáp án ID: " + d.getId());
				}

			}
			// Không có ID → tạo đáp án mới
			else {
				da = new DapAn();
			}

			da.setNoiDung(d.getNoiDung());

			da.setThuTu(d.getThuTu() != null ? d.getThuTu() : 0);

			da.setCauHoi(existing);

			return da;

		}).toList();

		// 4. Lưu câu hỏi + đồng bộ đáp án

		CauHoi saved = cauHoiService.updateWithDapAn(existing, dapAns, request.getIndexDapAnDung());

		// 5. Trả kết quả

		return ResponseEntity.status(HttpStatus.OK).body(saved);

	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> delete(@PathVariable Integer id) {

		try {

			cauHoiService.delete(id);

			return ResponseEntity.noContent().build();

		} catch (IllegalStateException e) {

			return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());

		} catch (RuntimeException e) {

			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		}
	}

	@PostMapping(value = "/import-excel", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> importExcel(@RequestParam("file") MultipartFile file,
			@RequestParam("quyTrinhId") Integer quyTrinhId) {

		try {

			QuyTrinh quyTrinh = quyTrinhService.findById(quyTrinhId);

			cauHoiService.importExcel(quyTrinh, file);

			return ResponseEntity.ok(Map.of("success", true, "message", "Import câu hỏi thành công!"));

		} catch (IllegalArgumentException e) {

			return ResponseEntity.badRequest().body(Map.of("success", false, "message", e.getMessage()));

		} catch (Exception e) {

			e.printStackTrace();

			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Map.of("success", false, "message", "Lỗi import Excel: " + e.getMessage()));
		}
	}

	@PostMapping("/{id}/sao-chep")
	public ResponseEntity<?> saoChep(@PathVariable Integer id) {

		try {

			CauHoi cauHoiMoi = cauHoiService.saoChep(id);

			return ResponseEntity.status(HttpStatus.CREATED).body(cauHoiMoi);

		} catch (IllegalArgumentException e) {

			return ResponseEntity.badRequest().body(Map.of("success", false, "message", e.getMessage()));

		} catch (Exception e) {

			e.printStackTrace();

			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Map.of("success", false, "message", "Lỗi sao chép câu hỏi: " + e.getMessage()));
		}
	}

//	@GetMapping
//	public ResponseEntity<List<CauHoi>> findAll() {
//		return ResponseEntity.ok(cauHoiService.findAll());
//	}

//	@GetMapping("/{id}")
//	public ResponseEntity<CauHoi> findById(@PathVariable Integer id) {
//		return ResponseEntity.ok(cauHoiService.findById(id));
//	}

//	@GetMapping("/quy-trinh/{quyTrinhId}")
//	public ResponseEntity<List<CauHoi>> findByQuyTrinhId(@PathVariable Integer quyTrinhId) {
//		return ResponseEntity.ok(cauHoiService.findByQuyTrinhId(quyTrinhId));
//	}

//	@GetMapping("/bai-kiem-tra/{baiKiemTraId}")
//	public ResponseEntity<List<CauHoi>> findByBaiKiemTraId(@PathVariable Integer baiKiemTraId) {
//		return ResponseEntity.ok(cauHoiService.findByBaiKiemTraId(baiKiemTraId));
//	}

//	@PatchMapping("/{cauHoiId}/dap-an-dung/{dapAnId}")
//	public ResponseEntity<CauHoi> setDapAnDung(@PathVariable Integer cauHoiId, @PathVariable Integer dapAnId) {
//		return ResponseEntity.ok(cauHoiService.setDapAnDung(cauHoiId, dapAnId));
//	}
}
