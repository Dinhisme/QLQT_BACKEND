package com.bvps.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bvps.auth.AuthenticationResponse;
import com.bvps.dto.BaiKiemTraTrangChu;
import com.bvps.dto.KetQuaBKTRResponse;
import com.bvps.dto.KhoaPhongResponse;
import com.bvps.dto.TrangChu;
import com.bvps.model.BaiKiemTra;
import com.bvps.model.BaiKiemTraKhoaPhong;
import com.bvps.model.BaiKiemTraQuyTrinh;
import com.bvps.model.KetQuaLamBai;
import com.bvps.model.NguoiDung;
import com.bvps.model.QuyTrinh;
import com.bvps.security.JwtService;
import com.bvps.service.BaiKiemTraService;
import com.bvps.service.CauHoiService;
import com.bvps.service.KetQuaLamBaiService;
import com.bvps.service.NguoiDungService;
import com.bvps.service.QuyTrinhService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/trang-chu")
@RequiredArgsConstructor
public class TrangChuController {

	@Autowired
	private JwtService authenticationService;

	@Autowired
	private NguoiDungService nguoiDungService;

	@Autowired
	private QuyTrinhService quyTrinhService;

	@Autowired
	private CauHoiService cauHoiService;

	@Autowired
	private BaiKiemTraService baiKiemTraService;

	@Autowired
	private KetQuaLamBaiService ketQuaLamBaiService;

	@GetMapping("/verify-token")
	public ResponseEntity<AuthenticationResponse> verifyToken(@RequestHeader("Authorization") String token) {

		String username = authenticationService.extractUsername(token.replace("Bearer ", ""));

		NguoiDung user = nguoiDungService.findByTaiKhoan(username);

		AuthenticationResponse response = new AuthenticationResponse();
		response.setHoTen(user.getHoTen());
		response.setRole(user.getRole());
		response.setKhoaPhong(user.getKhoaPhong().getTen());
		response.setToken(token);

		return ResponseEntity.ok(response);

	}

	public List<BaiKiemTraTrangChu> mappBaiKiemTraTrangChu(List<BaiKiemTra> baiKiemTras) {

		List<BaiKiemTraTrangChu> baiKiemTraTrangChus = new ArrayList<>();

		for (BaiKiemTra baiKiemTra : baiKiemTras) {
			BaiKiemTraTrangChu baiKiemTraTrangChu = new BaiKiemTraTrangChu();

			baiKiemTraTrangChu.setId(baiKiemTra.getId());
			baiKiemTraTrangChu.setTenBaiKiem(baiKiemTra.getTenBaiKiem());
			baiKiemTraTrangChu.setMoTa(baiKiemTra.getMoTa());
			baiKiemTraTrangChu.setNgayTao(baiKiemTra.getNgayTao());
			baiKiemTraTrangChu.setTrangThai(baiKiemTra.getTrangThai());

			int tongSoCauHoi = 0;
			for (BaiKiemTraQuyTrinh item : baiKiemTra.getBaiKiemTraQuyTrinhs()) {

				QuyTrinh quyTrinh = item.getQuyTrinh();

				tongSoCauHoi = tongSoCauHoi + quyTrinh.getCauHois().size();
			}

			baiKiemTraTrangChu.setTongSoCauHoi(tongSoCauHoi);

			baiKiemTraTrangChu.setThoiGianLamBai(baiKiemTra.getThoiGianLamBai());
			baiKiemTraTrangChu.setThoiGianBatDau(baiKiemTra.getThoiGianBatDau());
			baiKiemTraTrangChu.setThoiGianKetThuc(baiKiemTra.getThoiGianKetThuc());

			List<KhoaPhongResponse> khoaPhongResponses = new ArrayList<>();

			for (BaiKiemTraKhoaPhong baiKiemTraKhoaPhong : baiKiemTra.getBaiKiemTraKhoaPhongs()) {
				KhoaPhongResponse khoaPhongResponse = new KhoaPhongResponse();
				khoaPhongResponse.setId(baiKiemTraKhoaPhong.getKhoaPhong().getId());
				khoaPhongResponse.setTen(baiKiemTraKhoaPhong.getKhoaPhong().getTen());

				khoaPhongResponses.add(khoaPhongResponse);
			}

			baiKiemTraTrangChu.setKhoaPhongs(khoaPhongResponses);

			baiKiemTraTrangChus.add(baiKiemTraTrangChu);

		}

		return baiKiemTraTrangChus;
	}

	@GetMapping
	public ResponseEntity<TrangChu> getDataTrangChu(@RequestHeader("Authorization") String token) {

		String tokenRpl = token.replace("Bearer ", "");

		String username = authenticationService.extractUsername(tokenRpl);

		NguoiDung nguoiDung = nguoiDungService.findByTaiKhoan(username);

		TrangChu trangChu = new TrangChu();

		// thống kê sidebar
		trangChu.setSoLuongQT(quyTrinhService.findByKP(nguoiDung.getKhoaPhong().getId()).size());
		trangChu.setSoLuongCH(cauHoiService.findByKP(nguoiDung.getKhoaPhong().getId()).size());
		trangChu.setSoLuongBKT(baiKiemTraService.findByKP(nguoiDung.getKhoaPhong().getId()).size());

		List<BaiKiemTra> baiKiemTraChuaLams = baiKiemTraService.findChuaLamByNguoiDungId(nguoiDung.getId(),
				nguoiDung.getKhoaPhong().getId());
		List<BaiKiemTra> baiKiemTras = baiKiemTraService.findBaiKiemTraByKP(nguoiDung.getKhoaPhong().getId());

		trangChu.setListTongBktrChuaLam(mappBaiKiemTraTrangChu(baiKiemTraChuaLams));
		trangChu.setListTongBktr(mappBaiKiemTraTrangChu(baiKiemTras));

		List<KetQuaLamBai> ketQuaLamBais = ketQuaLamBaiService.findByNguoiDungId(nguoiDung.getId());

		List<KetQuaBKTRResponse> bktrResponses = new ArrayList<>();

		for (KetQuaLamBai ketQuaLamBai : ketQuaLamBais) {

			KetQuaBKTRResponse bktrResponse = new KetQuaBKTRResponse();

			bktrResponse.setTenBaiKiem(ketQuaLamBai.getBaiKiemTra().getTenBaiKiem());

			int tongSoCauHoi = 0;
			for (BaiKiemTraQuyTrinh item : ketQuaLamBai.getBaiKiemTra().getBaiKiemTraQuyTrinhs()) {
				QuyTrinh quyTrinh = item.getQuyTrinh();
				tongSoCauHoi = tongSoCauHoi + quyTrinh.getCauHois().size();
			}
			bktrResponse.setSoLuongCauHoi(tongSoCauHoi);

			bktrResponse.setSoLuongCauLam(ketQuaLamBaiService.soLuongCauDaLam(ketQuaLamBai.getId()));

			bktrResponse.setThoiGianBat(ketQuaLamBai.getThoiGianBat());
			bktrResponse.setThoiGianNop(ketQuaLamBai.getThoiGianNop());

			bktrResponse.setTrangThai(ketQuaLamBai.getTrangThai());
			if (ketQuaLamBai.getTrangThai() == 2) {
				bktrResponse.setTongDiem(ketQuaLamBai.getTongDiem());
			} else {
				bktrResponse.setTongDiem(0);
			}

			bktrResponses.add(bktrResponse);
		}

		trangChu.setListKq(bktrResponses);

		return ResponseEntity.ok(trangChu);
	}

}
