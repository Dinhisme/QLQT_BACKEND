package com.bvps.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bvps.auth.AuthenticationRequest;
import com.bvps.auth.AuthenticationResponse;
import com.bvps.model.NguoiDung;
import com.bvps.security.JwtService;
import com.bvps.service.NguoiDungService;

@RestController
@RequestMapping("/qlqt/auth")
public class LoginController {

	@Autowired
	private NguoiDungService nguoiDungService;

	@Autowired
	private JwtService jwtService;

	// Hàm chuyển đổi chuỗi hex sang chuỗi ASCII
	public String decodeHexToAscii(String hexString) {
		// 1. Kiểm tra null hoặc rỗng
		if (hexString == null || hexString.isEmpty()) {
			return "";
		}

		// 2. Loại bỏ tiền tố "0x" nếu có
		if (hexString.startsWith("0x")) {
			hexString = hexString.substring(2);
		}

		StringBuilder result = new StringBuilder();

		// 3. Kiểm tra độ dài chẵn
		if (hexString.length() % 2 != 0) {
			throw new IllegalArgumentException("Chuỗi hex phải có độ dài chẵn!");
		}

		for (int i = 0; i < hexString.length(); i += 2) {
			String hexByte = hexString.substring(i, i + 2);
			// Bây giờ hexByte sẽ là "31", "35",... thay vì "0x"
			int decimal = Integer.parseInt(hexByte, 16);
			result.append((char) decimal);
		}
		return result.toString();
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

	@PostMapping("/login")
	public ResponseEntity<AuthenticationResponse> login(@RequestBody AuthenticationRequest request) {

		NguoiDung user = nguoiDungService.findByTaiKhoan(request.getUsername());

		if (user == null)
			return ResponseEntity.status(404).build();

		if (!(decodeHexToAscii(user.getMatKhau())).matches(request.getPassword()))
			return ResponseEntity.status(401).build();

		String token = jwtService.generateToken(user);

		AuthenticationResponse response = new AuthenticationResponse();
		response.setHoTen(user.getHoTen());
		response.setRole(user.getRole());
		response.setKhoaPhong(user.getKhoaPhong().getTen());
		response.setToken(token);

		return ResponseEntity.ok(response);
	}

	@GetMapping("/{tk}")
	public ResponseEntity<NguoiDung> findByTK(@PathVariable String tk) {
		NguoiDung nd = nguoiDungService.findByTaiKhoan(tk);
		if (nd == null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(nd);
	}

}
