package com.bvps.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bvps.dto.QuyTrinhSearch;
import com.bvps.model.QuyTrinh;
import com.bvps.service.QuyTrinhService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/tim-kiem")
@RequiredArgsConstructor
public class TimKiemController {

	@Autowired
	private QuyTrinhService quyTrinhService;

	// api tìm kiếm văn bản
	@GetMapping("/quy-trinh")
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

		Collections.reverse(quyTrinhSearchs);

		return ResponseEntity.ok(quyTrinhSearchs);
	}
}
