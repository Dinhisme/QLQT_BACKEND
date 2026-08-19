package com.bvps.controller;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.bvps.dto.BaiKiemTraResponse;
import com.bvps.dto.KhoaPhongResponse;
import com.bvps.dto.NguoiDungResponse;
import com.bvps.model.NguoiDung;
import com.bvps.service.NguoiDungService;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/nguoi-dung")
@RequiredArgsConstructor
public class NguoiDungController {

	@Autowired
	private NguoiDungService nguoiDungService;

	@GetMapping
	public ResponseEntity<List<NguoiDungResponse>> findAll() {

		List<NguoiDungResponse> nguoiDungResponses = new ArrayList<>();
		List<NguoiDung> nguoiDungs = nguoiDungService.findAll();

		for (NguoiDung nguoiDung : nguoiDungs) {
			NguoiDungResponse nguoiDungResponse = new NguoiDungResponse();
			nguoiDungResponse.setId(nguoiDung.getId());
			nguoiDungResponse.setHoTen(nguoiDung.getHoTen());
			nguoiDungResponse.setTaiKhoan(nguoiDung.getTaiKhoan());
			nguoiDungResponse.setMatKhau(nguoiDung.getMatKhau());

			KhoaPhongResponse khoaPhongResponse = new KhoaPhongResponse();
			khoaPhongResponse.setId(nguoiDung.getKhoaPhong().getId());
			khoaPhongResponse.setTen(nguoiDung.getKhoaPhong().getTen());

			nguoiDungResponse.setKhoaPhong(khoaPhongResponse);
			nguoiDungResponse.setRole(nguoiDung.getRole());
			nguoiDungResponse.setXoa(nguoiDung.getXoa());
			
			nguoiDungResponse.setKetQuaLamBais(nguoiDung.getKetQuaLamBais());
			
			nguoiDungResponses.add(nguoiDungResponse);

		}

		return ResponseEntity.ok(nguoiDungResponses);
	}

	@GetMapping("/{id}")
	public ResponseEntity<NguoiDung> findById(@PathVariable Integer id) {
		return ResponseEntity.ok(nguoiDungService.findById(id));
	}

	@GetMapping("/tai-khoan/{taiKhoan}")
	public ResponseEntity<NguoiDung> findByTaiKhoan(@PathVariable String taiKhoan) {
		return ResponseEntity.ok(nguoiDungService.findByTaiKhoan(taiKhoan));
	}

	public String encodeAsciiToHex(String input) {
		StringBuilder hexResult = new StringBuilder();

		for (char c : input.toCharArray()) {
			// Lấy mã ASCII của ký tự và chuyển sang hex (2 ký tự)
			String hex = Integer.toHexString((int) c);

			// Đảm bảo luôn có 2 ký tự hex (thêm '0' nếu cần)
			if (hex.length() == 1) {
				hex = "0" + hex;
			}
			hexResult.append(hex);
		}
		return hexResult.toString();
	}
	
	@PostMapping
	public ResponseEntity<NguoiDung> create(@RequestBody NguoiDung nguoiDung) {
	
		nguoiDung.setMatKhau(encodeAsciiToHex(nguoiDung.getMatKhau()));
		
		return ResponseEntity.status(HttpStatus.CREATED).body(nguoiDungService.save(nguoiDung));
	}

	@PutMapping("/{id}")
	public ResponseEntity<NguoiDung> update(@PathVariable Integer id, @RequestBody NguoiDung nguoiDung) {
		
		nguoiDung.setMatKhau(encodeAsciiToHex(nguoiDung.getMatKhau()));
		
		return ResponseEntity.ok(nguoiDungService.update(id, nguoiDung));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> softDelete(@PathVariable Integer id) {
		nguoiDungService.softDelete(id);
		return ResponseEntity.noContent().build();
	}
}