package com.bvps.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bvps.dto.TrangChu;
import com.bvps.model.QuyTrinh;
import com.bvps.service.BaiKiemTraService;
import com.bvps.service.CauHoiService;
import com.bvps.service.KetQuaLamBaiService;
import com.bvps.service.NguoiDungService;
import com.bvps.service.QuyTrinhService;

@RestController
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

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

	@GetMapping
	public ResponseEntity<TrangChu> getDataTrangChu() {
		TrangChu trangChu = new TrangChu();

		trangChu.setSoLuongQT(quyTrinhService.findAll().size());
		trangChu.setSoLuongCH(cauHoiService.findAll().size());
		trangChu.setSoLuongBKT(baiKiemTraService.findAll().size());
		trangChu.setSoLuongKQLB(ketQuaLamBaiService.findAll().size());

		trangChu.setListKq(ketQuaLamBaiService.findAll());

		return ResponseEntity.ok(trangChu);
	}

}
