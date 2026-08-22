package com.bvps.controller;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.bind.annotation.*;

import com.bvps.dto.AddQuyTrinhRequest;
import com.bvps.dto.BaiKiemTraRequest;
import com.bvps.dto.BaiKiemTraResponse;
import com.bvps.dto.KhoaPhongResponse;
import com.bvps.dto.QuyTrinhResponse;
import com.bvps.model.BaiKiemTra;
import com.bvps.model.BaiKiemTraKhoaPhong;
import com.bvps.model.BaiKiemTraQuyTrinh;
import com.bvps.model.KetQuaLamBai;
import com.bvps.model.KhoaPhong;
import com.bvps.model.NguoiDung;
import com.bvps.model.QuyTrinh;
import com.bvps.repository.BaiKiemTraQuyTrinhRepository;
import com.bvps.security.JwtService;
import com.bvps.service.BaiKiemTraService;
import com.bvps.service.NguoiDungService;
import com.bvps.service.QuyTrinhService;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/bai-kiem-tra")
@RequiredArgsConstructor
public class BaiKiemTraController {

	private final BaiKiemTraQuyTrinhRepository baiKiemTraQuyTrinhRepository;

	private final SecurityFilterChain filterChain;

	@Autowired
	private BaiKiemTraService baiKiemTraService;

	@Autowired
	private QuyTrinhService quyTrinhService;

	@Autowired
	private JwtService authenticationService;

	@Autowired
	private NguoiDungService nguoiDungService;

	BaiKiemTraController(SecurityFilterChain filterChain, BaiKiemTraQuyTrinhRepository baiKiemTraQuyTrinhRepository) {
		this.filterChain = filterChain;
		this.baiKiemTraQuyTrinhRepository = baiKiemTraQuyTrinhRepository;
	}

	@GetMapping
	public ResponseEntity<List<BaiKiemTraResponse>> findAll(@RequestParam(required = false) Integer trangThai,
			@RequestParam(required = false) String ten) {

		List<BaiKiemTraResponse> baiKiemTraResponses = new ArrayList<>();

		List<BaiKiemTra> baiKiemTras = baiKiemTraService.findAll();

		for (BaiKiemTra baiKiemTra : baiKiemTras) {

			BaiKiemTraResponse response = new BaiKiemTraResponse();

			response.setId(baiKiemTra.getId());
			response.setTenBaiKiem(baiKiemTra.getTenBaiKiem());
			response.setMoTa(baiKiemTra.getMoTa());
			response.setNgayTao(baiKiemTra.getNgayTao());
			response.setTrangThai(baiKiemTra.getTrangThai());
			response.setTronCauHoi(baiKiemTra.getTronCauHoi());

			// =========================
			// KHOA PHONG
			// =========================

			List<KhoaPhongResponse> khoaPhongs = new ArrayList<>();

			for (BaiKiemTraKhoaPhong item : baiKiemTra.getBaiKiemTraKhoaPhongs()) {

				KhoaPhong khoaPhong = item.getKhoaPhong();

				KhoaPhongResponse kp = new KhoaPhongResponse();

				kp.setId(khoaPhong.getId());
				kp.setTen(khoaPhong.getTen());

				khoaPhongs.add(kp);
			}

			response.setKhoaPhongs(khoaPhongs);

			// QUY TRINH
			int tongSoCauHoi = 0;

			List<QuyTrinhResponse> quyTrinhs = new ArrayList<>();

			for (BaiKiemTraQuyTrinh item : baiKiemTra.getBaiKiemTraQuyTrinhs()) {

				QuyTrinh quyTrinh = item.getQuyTrinh();
				QuyTrinhResponse quyTrinhResponse = new QuyTrinhResponse();

				quyTrinhResponse.setId(quyTrinh.getId());
				quyTrinhResponse.setSo(quyTrinh.getSo());
				quyTrinhResponse.setTenQuyTrinh(quyTrinh.getTenQuyTrinh());
				quyTrinhResponse.setLoaiQuyTrinh(quyTrinh.getLoaiQuyTrinh());
				quyTrinhResponse.setCauHois(quyTrinh.getCauHois());

				tongSoCauHoi = tongSoCauHoi + quyTrinh.getCauHois().size();

				quyTrinhs.add(quyTrinhResponse);
			}

			response.setQuyTrinhs(quyTrinhs);

			// THỐNG KÊ

			int tongSoLuotThi = baiKiemTra.getKetQuaLamBais().size();

			double tongDiem = 0;
			int tongSoKQ = 0;

			int soNguoiDat = 0;
			for (KetQuaLamBai ketQuaLamBai : baiKiemTra.getKetQuaLamBais()) {

				if (ketQuaLamBai.getTongDiem() != null) {
					tongDiem += ketQuaLamBai.getTongDiem();
					tongSoKQ++;
				}

				if (ketQuaLamBai.getTongDiem() >= 5) {
					soNguoiDat++;
				}
			}

			double diemTrungBinh = tongSoKQ > 0 ? tongDiem / tongSoKQ : 0;

			response.setTongSoCauHoi(tongSoCauHoi);
			response.setDiemTrungBinh(diemTrungBinh);
			response.setTongSoLuotThi(tongSoLuotThi);

			double tiLeDat = 0;

			if (tongSoLuotThi > 0) {
				tiLeDat = (double) soNguoiDat / tongSoLuotThi * 100;
			}

			response.setTiLeDat(tiLeDat);

			// =========================
			// THỜI GIAN
			// =========================

			response.setThoiGianBatDau(baiKiemTra.getThoiGianBatDau());

			response.setThoiGianKetThuc(baiKiemTra.getThoiGianKetThuc());

			response.setThoiGianLamBai(baiKiemTra.getThoiGianLamBai());

			baiKiemTraResponses.add(response);
		}

//		if (ten != null && !ten.isBlank()) {
//			return ResponseEntity.ok(baiKiemTraService.findByTen(ten));
//		}
//		if (trangThai != null) {
//			return ResponseEntity.ok(baiKiemTraService.findByTrangThai(trangThai));
//		}

		return ResponseEntity.ok(baiKiemTraResponses);
	}

	@GetMapping("/khoa-phong")
	public ResponseEntity<List<BaiKiemTraResponse>> findAllByKP(@RequestParam(required = false) Integer trangThai,
			@RequestParam(required = false) String ten, @RequestHeader("Authorization") String token) {

		String tokenRpl = token.replace("Bearer ", "");

		String username = authenticationService.extractUsername(tokenRpl);

		NguoiDung nguoiDung = nguoiDungService.findByTaiKhoan(username);

		List<BaiKiemTraResponse> baiKiemTraResponses = new ArrayList<>();

		List<BaiKiemTra> baiKiemTras = baiKiemTraService.findByKP(nguoiDung.getKhoaPhong().getId());

		for (BaiKiemTra baiKiemTra : baiKiemTras) {

			BaiKiemTraResponse response = new BaiKiemTraResponse();

			response.setId(baiKiemTra.getId());
			response.setTenBaiKiem(baiKiemTra.getTenBaiKiem());
			response.setMoTa(baiKiemTra.getMoTa());
			response.setNgayTao(baiKiemTra.getNgayTao());
			response.setTrangThai(baiKiemTra.getTrangThai());
			response.setTronCauHoi(baiKiemTra.getTronCauHoi());

			// =========================
			// KHOA PHONG
			// =========================

			List<KhoaPhongResponse> khoaPhongs = new ArrayList<>();

			for (BaiKiemTraKhoaPhong item : baiKiemTra.getBaiKiemTraKhoaPhongs()) {

				KhoaPhong khoaPhong = item.getKhoaPhong();

				KhoaPhongResponse kp = new KhoaPhongResponse();

				kp.setId(khoaPhong.getId());
				kp.setTen(khoaPhong.getTen());

				khoaPhongs.add(kp);
			}

			response.setKhoaPhongs(khoaPhongs);

			// QUY TRINH
			int tongSoCauHoi = 0;

			List<QuyTrinhResponse> quyTrinhs = new ArrayList<>();

			for (BaiKiemTraQuyTrinh item : baiKiemTra.getBaiKiemTraQuyTrinhs()) {

				QuyTrinh quyTrinh = item.getQuyTrinh();
				QuyTrinhResponse quyTrinhResponse = new QuyTrinhResponse();

				quyTrinhResponse.setId(quyTrinh.getId());
				quyTrinhResponse.setSo(quyTrinh.getSo());
				quyTrinhResponse.setTenQuyTrinh(quyTrinh.getTenQuyTrinh());
				quyTrinhResponse.setLoaiQuyTrinh(quyTrinh.getLoaiQuyTrinh());
				quyTrinhResponse.setCauHois(quyTrinh.getCauHois());

				tongSoCauHoi = tongSoCauHoi + quyTrinh.getCauHois().size();

				quyTrinhs.add(quyTrinhResponse);
			}

			response.setQuyTrinhs(quyTrinhs);

			// THỐNG KÊ

			int tongSoLuotThi = baiKiemTra.getKetQuaLamBais().size();

			double tongDiem = 0;
			int tongSoKQ = 0;

			int soNguoiDat = 0;
			for (KetQuaLamBai ketQuaLamBai : baiKiemTra.getKetQuaLamBais()) {

				if (ketQuaLamBai.getTongDiem() != null) {
					tongDiem += ketQuaLamBai.getTongDiem();
					tongSoKQ++;
				}
				if (ketQuaLamBai.getTongDiem() >= 5) {
					soNguoiDat++;
				}
			}

			double diemTrungBinh = tongSoKQ > 0 ? tongDiem / tongSoKQ : 0;

			response.setTongSoCauHoi(tongSoCauHoi);
			response.setDiemTrungBinh(diemTrungBinh);
			response.setTongSoLuotThi(tongSoLuotThi);

			double tiLeDat = 0;

			if (tongSoLuotThi > 0) {
				tiLeDat = (double) soNguoiDat / tongSoLuotThi * 100;
			}

			response.setTiLeDat(tiLeDat);

			// =========================
			// THỜI GIAN
			// =========================

			response.setThoiGianBatDau(baiKiemTra.getThoiGianBatDau());

			response.setThoiGianKetThuc(baiKiemTra.getThoiGianKetThuc());

			response.setThoiGianLamBai(baiKiemTra.getThoiGianLamBai());

			baiKiemTraResponses.add(response);
		}

//		if (ten != null && !ten.isBlank()) {
//			return ResponseEntity.ok(baiKiemTraService.findByTen(ten));
//		}
//		if (trangThai != null) {
//			return ResponseEntity.ok(baiKiemTraService.findByTrangThai(trangThai));
//		}

		return ResponseEntity.ok(baiKiemTraResponses);
	}

	@GetMapping("/{id}")
	public ResponseEntity<BaiKiemTra> findById(@PathVariable Integer id) {
		return ResponseEntity.ok(baiKiemTraService.findById(id));
	}

	@GetMapping("/{id}/quy-trinh")
	public ResponseEntity<List<QuyTrinh>> getQuyTrinhs(@PathVariable Integer id) {
		return ResponseEntity.ok(quyTrinhService.findByBaiKiemTraId(id));
	}

//	@GetMapping("/chua-lam")
//	public ResponseEntity<List<BaiKiemTra>> findChuaLam(@RequestParam Integer nguoiDungId, ) {
//		return ResponseEntity.ok(baiKiemTraService.findChuaLamByNguoiDungId(nguoiDungId));
//	}

	/**
	 * Tạo bài kiểm tra + gán quy trình trong 1 request duy nhất. Nhờ cascade = ALL,
	 * chỉ cần save BaiKiemTra là BaiKiemTraQuyTrinh được lưu theo.
	 */
	@PostMapping
	public ResponseEntity<BaiKiemTra> create(@RequestBody BaiKiemTraRequest request,
			@RequestHeader("Authorization") String token) {

		String tokenRpl = token.replace("Bearer ", "");

		String username = authenticationService.extractUsername(tokenRpl);

		NguoiDung nguoiDung = nguoiDungService.findByTaiKhoan(username);

		BaiKiemTra baiKiemTra = new BaiKiemTra();

		baiKiemTra.setKhoaPhong(nguoiDung.getKhoaPhong());

		baiKiemTra.setTenBaiKiem(request.getTenBaiKiem());
		baiKiemTra.setMoTa(request.getMoTa());
		baiKiemTra.setTrangThai(request.getTrangThai() != null ? request.getTrangThai() : 1);
		baiKiemTra.setTronCauHoi(request.getTronCauHoi());

		baiKiemTra.setThoiGianBatDau(request.getThoiGianBatDau());
		baiKiemTra.setThoiGianKetThuc(request.getThoiGianKetThuc());
		baiKiemTra.setThoiGianLamBai(request.getThoiGianLamBai());

		return ResponseEntity.status(HttpStatus.CREATED).body(baiKiemTraService.saveWithQuyTrinhAndKhoaPhong(baiKiemTra,
				request.getQuyTrinhIds(), request.getKhoaPhongIds()));
	}

	@PutMapping("/{id}")
	public ResponseEntity<BaiKiemTra> update(@PathVariable Integer id, @RequestBody BaiKiemTraRequest request) {

		BaiKiemTra baiKiemTra = baiKiemTraService.findById(id);

		baiKiemTra.setTenBaiKiem(request.getTenBaiKiem());
		baiKiemTra.setMoTa(request.getMoTa());
		baiKiemTra.setTrangThai(request.getTrangThai());
		baiKiemTra.setTronCauHoi(request.getTronCauHoi());

		baiKiemTra.setThoiGianBatDau(request.getThoiGianBatDau());
		baiKiemTra.setThoiGianKetThuc(request.getThoiGianKetThuc());
		baiKiemTra.setThoiGianLamBai(request.getThoiGianLamBai());

		return ResponseEntity.ok(baiKiemTraService.updateWithQuyTrinhAndKhoaPhong(baiKiemTra, request.getQuyTrinhIds(),
				request.getKhoaPhongIds()));
	}

	/** Thêm 1 quy trình vào bài đã tồn tại */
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