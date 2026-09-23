package com.bvps.controller;

import lombok.RequiredArgsConstructor;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

//import com.bvps.model.DapAn;
//import com.bvps.service.DapAnService;
//
//import java.util.List;

@RestController
@RequestMapping("/api/dap-an")
@RequiredArgsConstructor
public class DapAnController {

//	private DapAnService dapAnService;
//
//	@GetMapping("/cau-hoi/{cauHoiId}")
//	public ResponseEntity<List<DapAn>> findByCauHoiId(@PathVariable Integer cauHoiId) {
//		return ResponseEntity.ok(dapAnService.findByCauHoiId(cauHoiId));
//	}
//
//	@GetMapping("/{id}")
//	public ResponseEntity<DapAn> findById(@PathVariable Integer id) {
//		return ResponseEntity.ok(dapAnService.findById(id));
//	}
//
//	@PostMapping
//	public ResponseEntity<DapAn> create(@RequestBody DapAn dapAn) {
//		return ResponseEntity.status(HttpStatus.CREATED).body(dapAnService.save(dapAn));
//	}
//
//	@PutMapping("/{id}")
//	public ResponseEntity<DapAn> update(@PathVariable Integer id, @RequestBody DapAn dapAn) {
//		return ResponseEntity.ok(dapAnService.update(id, dapAn));
//	}
//
//	@DeleteMapping("/{id}")
//	public ResponseEntity<Void> delete(@PathVariable Integer id) {
//		dapAnService.delete(id);
//		return ResponseEntity.noContent().build();
//	}
//
//	@DeleteMapping("/cau-hoi/{cauHoiId}")
//	public ResponseEntity<Void> deleteByCauHoiId(@PathVariable Integer cauHoiId) {
//		dapAnService.deleteByCauHoiId(cauHoiId);
//		return ResponseEntity.noContent().build();
//	}
}