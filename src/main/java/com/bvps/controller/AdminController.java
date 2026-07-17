package com.bvps.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bvps.service.NguoiDungService;

@RestController
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

	@Autowired
	private NguoiDungService nguoiDungService;


	public int getCurrentQuarter() {
		int month = LocalDate.now().getMonthValue(); // lấy tháng hiện tại
		return (month - 1) / 3 + 1;
	}


}
