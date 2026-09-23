package com.bvps.service.impl;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bvps.model.CauHoi;
import com.bvps.model.DapAn;
import com.bvps.model.QuyTrinh;
import com.bvps.repository.CauHoiRepository;
import com.bvps.repository.DapAnRepository;
import com.bvps.repository.KetQuaChiTietRepository;
import com.bvps.service.CauHoiService;

import org.apache.poi.ss.usermodel.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CauHoiServiceImpl implements CauHoiService {

	@Autowired
	private CauHoiRepository cauHoiRepository;

	@Autowired
	private DapAnRepository dapAnRepository;
	
	@Autowired
	private KetQuaChiTietRepository ketQuaChiTietRepository;


	@Override
	public List<CauHoi> findAll() {
		return cauHoiRepository.findAll();
	}

	@Override
	public CauHoi findById(Integer id) {
		return cauHoiRepository.findById(id)
				.orElseThrow(() -> new EntityNotFoundException("Không tìm thấy câu hỏi với id: " + id));
	}

	@Override
	@Transactional
	public CauHoi saveWithDapAn(CauHoi cauHoi, List<DapAn> dapAns, int indexDapAnDung) {
		if (dapAns == null || dapAns.isEmpty()) {
			throw new IllegalArgumentException("Câu hỏi phải có ít nhất 1 đáp án");
		}
		if (indexDapAnDung < 0 || indexDapAnDung >= dapAns.size()) {
			throw new IllegalArgumentException("indexDapAnDung không hợp lệ");
		}

		// 1. Lưu câu hỏi (chưa có dapAnDungId)
		cauHoi.setDapAnDung(null);
		CauHoi savedCauHoi = cauHoiRepository.save(cauHoi);

		// 2. Lưu từng đáp án
		for (int i = 0; i < dapAns.size(); i++) {
			dapAns.get(i).setCauHoi(savedCauHoi);
			dapAns.get(i).setThuTu(i + 1);
		}

		List<DapAn> savedDapAns = dapAnRepository.saveAll(dapAns);

		// 3. Gán đáp án đúng
		savedCauHoi.setDapAnDung(savedDapAns.get(indexDapAnDung));
		return cauHoiRepository.save(savedCauHoi);
	}

	@Override
	@Transactional
	public CauHoi updateWithDapAn(CauHoi cauHoi, List<DapAn> dapAns, int indexDapAnDung) {

		// 1. Kiểm tra dữ liệu

		if (dapAns == null || dapAns.isEmpty()) {
			throw new IllegalArgumentException("Câu hỏi phải có ít nhất 1 đáp án");
		}

		if (indexDapAnDung < 0 || indexDapAnDung >= dapAns.size()) {

			throw new IllegalArgumentException("indexDapAnDung không hợp lệ");
		}


		// 2. Lưu câu hỏi

		cauHoi.setDapAnDung(null);

		CauHoi savedCauHoi = cauHoiRepository.save(cauHoi);

		// 3. Lấy toàn bộ đáp án cũ

		List<DapAn> dapAnsCu = dapAnRepository.findByCauHoi_Id(savedCauHoi.getId());

		// 4. Lấy ID các đáp án mới

		Set<Integer> dapAnIdsMoi = dapAns.stream().filter(d -> d.getId() != null).map(DapAn::getId)
				.collect(Collectors.toSet());

		// 5. Tìm các đáp án cũ không còn sử dụng

		List<DapAn> dapAnCanXoa = dapAnsCu.stream()
				.filter(dapAn -> dapAn.getId() != null && !dapAnIdsMoi.contains(dapAn.getId())).toList();


		// 6. Xóa đáp án dư
		
		if (!dapAnCanXoa.isEmpty()) {

			/*
			 * Nếu đáp án đang là đáp án đúng thì bỏ liên kết trước khi xóa.
			 */

			if (savedCauHoi.getDapAnDung() != null && dapAnCanXoa.contains(savedCauHoi.getDapAnDung())) {

				savedCauHoi.setDapAnDung(null);

				cauHoiRepository.save(savedCauHoi);
			}

			dapAnRepository.deleteAll(dapAnCanXoa);

			/*
			 * Đảm bảo Hibernate thực hiện DELETE ngay trong transaction trước khi thực hiện
			 * các thao tác tiếp theo.
			 */

			dapAnRepository.flush();
		}

		// 7. Cập nhật / tạo đáp án

		for (int i = 0; i < dapAns.size(); i++) {

			DapAn dapAn = dapAns.get(i);

			dapAn.setCauHoi(savedCauHoi);

			dapAn.setThuTu(i + 1);
		}

		// 8. Lưu danh sách đáp án

		List<DapAn> savedDapAns = dapAnRepository.saveAll(dapAns);

		// 9. Xác định đáp án đúng

		DapAn dapAnDung = savedDapAns.get(indexDapAnDung);

		savedCauHoi.setDapAnDung(dapAnDung);

		// 10. Lưu lại câu hỏi

		return cauHoiRepository.save(savedCauHoi);
	}

//	@Override
//	@Transactional
//	public CauHoi updateWithDapAn(CauHoi cauHoiUpdate, List<DapAn> dapAns, int indexDapAnDung) {
//		
//		if (dapAns == null || dapAns.isEmpty()) {
//			throw new IllegalArgumentException("Câu hỏi phải có ít nhất 1 đáp án");
//		}
//		if (indexDapAnDung < 0 || indexDapAnDung >= dapAns.size()) {
//			throw new IllegalArgumentException("indexDapAnDung không hợp lệ");
//		}
//
//		// 1. Lưu câu hỏi (chưa có dapAnDungId)
//		cauHoiUpdate.setDapAnDung(null);
//		CauHoi savedCauHoi = cauHoiRepository.save(cauHoiUpdate);
//
//		// 2. Lưu từng đáp án
//		for (int i = 0; i < dapAns.size(); i++) {
//			dapAns.get(i).setCauHoi(savedCauHoi);
//			dapAns.get(i).setThuTu(i + 1);
//		}
//		List<DapAn> savedDapAns = dapAnRepository.saveAll(dapAns);
//
//		// 3. Gán đáp án đúng
//		savedCauHoi.setDapAnDung(savedDapAns.get(indexDapAnDung + 1));
//		return cauHoiRepository.save(savedCauHoi);
//		
//	}

	@Override
	@Transactional
	public void delete(Integer id) {

	    CauHoi cauHoi = cauHoiRepository.findById(id)
	            .orElseThrow(() ->
	                    new RuntimeException("Không tìm thấy câu hỏi!"));

	    // Kiểm tra câu hỏi đã từng xuất hiện trong kết quả thi chưa
	    boolean daSuDung = ketQuaChiTietRepository.existsByCauHoi_Id(id);

	    if (daSuDung) {
	        throw new IllegalStateException(
	                "Câu hỏi đã được sử dụng trong kết quả kiểm tra, không thể xóa!"
	        );
	    }

	    // Nếu chưa sử dụng thì xóa các đáp án trước
	    dapAnRepository.deleteByCauHoi_Id(id);

	    // Sau đó xóa câu hỏi
	    cauHoiRepository.delete(cauHoi);
	}

	@Override
	public List<CauHoi> findByQuyTrinhId(Integer quyTrinhId) {
		return cauHoiRepository.findByQuyTrinh_IdOrderByThuTu(quyTrinhId);
	}

	@Override
	public List<CauHoi> findByBaiKiemTraId(Integer baiKiemTraId) {
		return cauHoiRepository.findByBaiKiemTraId(baiKiemTraId);
	}

	@Override
	@Transactional
	public CauHoi setDapAnDung(Integer cauHoiId, Integer dapAnId) {
		CauHoi cauHoi = findById(cauHoiId);
		DapAn dapAn = dapAnRepository.findById(dapAnId)
				.orElseThrow(() -> new EntityNotFoundException("Không tìm thấy đáp án với id: " + dapAnId));
		if (!dapAn.getCauHoi().getId().equals(cauHoiId)) {
			throw new IllegalArgumentException("Đáp án không thuộc câu hỏi này");
		}
		cauHoi.setDapAnDung(dapAn);
		return cauHoiRepository.save(cauHoi);
	}

	@Override
	@Transactional
	public CauHoi saoChep(Integer id) {

		// 1. Tìm câu hỏi gốc

		CauHoi cauHoiGoc = cauHoiRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Không tìm thấy câu hỏi có ID = " + id));

		// 2. Tạo câu hỏi mới

		CauHoi cauHoiMoi = new CauHoi();

		cauHoiMoi.setNoiDung(cauHoiGoc.getNoiDung());

		cauHoiMoi.setLoaiCauHoi(cauHoiGoc.getLoaiCauHoi());

		cauHoiMoi.setThuTu(cauHoiGoc.getThuTu());

		cauHoiMoi.setTrangThai(cauHoiGoc.getTrangThai());

		cauHoiMoi.setQuyTrinh(cauHoiGoc.getQuyTrinh());

		// Chưa gán đáp án đúng
		cauHoiMoi.setDapAnDung(null);

		// 3. Lưu câu hỏi mới

		CauHoi savedCauHoi = cauHoiRepository.save(cauHoiMoi);

		// 4. Sao chép các đáp án

		List<DapAn> dapAnMoiList = new ArrayList<>();

		if (cauHoiGoc.getDapAns() != null) {

			for (DapAn dapAnGoc : cauHoiGoc.getDapAns()) {

				DapAn dapAnMoi = new DapAn();

				// Không copy ID
				dapAnMoi.setId(null);

				dapAnMoi.setNoiDung(dapAnGoc.getNoiDung());

				dapAnMoi.setThuTu(dapAnGoc.getThuTu());

				dapAnMoi.setCauHoi(savedCauHoi);

				dapAnMoiList.add(dapAnMoi);
			}
		}

		// 5. Lưu đáp án mới

		List<DapAn> savedDapAns = dapAnRepository.saveAll(dapAnMoiList);

		// 6. Xác định đáp án đúng

		if (cauHoiGoc.getDapAnDung() != null) {

			Integer dapAnDungId = cauHoiGoc.getDapAnDung().getId();

			DapAn dapAnDungMoi = null;

			for (int i = 0; i < cauHoiGoc.getDapAns().size(); i++) {

				DapAn dapAnGoc = cauHoiGoc.getDapAns().get(i);

				if (Objects.equals(dapAnGoc.getId(), dapAnDungId)) {

					dapAnDungMoi = savedDapAns.get(i);

					break;
				}
			}

			savedCauHoi.setDapAnDung(dapAnDungMoi);
		}

		// 7. Lưu lại câu hỏi

		return cauHoiRepository.save(savedCauHoi);
	}

	@Override
	@Transactional
	public void importExcel(QuyTrinh quyTrinh, MultipartFile file) throws IOException {

		// 1. Kiểm tra file

		if (file == null || file.isEmpty()) {
			throw new IllegalArgumentException("File Excel không được để trống");
		}

		String fileName = file.getOriginalFilename();

		if (fileName == null || !fileName.toLowerCase().endsWith(".xlsx")) {
			throw new IllegalArgumentException("Chỉ hỗ trợ file Excel định dạng .xlsx");
		}

		// 2. Kiểm tra quy trình

		// 3. Đọc file Excel

		try (InputStream inputStream = file.getInputStream(); Workbook workbook = new XSSFWorkbook(inputStream)) {

			Sheet sheet = workbook.getSheetAt(0);

			if (sheet == null) {
				throw new IllegalArgumentException("File Excel không có Sheet");
			}

			// 4. Duyệt từng dòng

			for (int rowIndex = 1; rowIndex <= sheet.getLastRowNum(); rowIndex++) {

				Row row = sheet.getRow(rowIndex);

				// Bỏ qua dòng trống
				if (isRowEmpty(row)) {
					continue;
				}

				// 5. Đọc dữ liệu theo cột

				// A - Câu hỏi
				String noiDung = getCellValue(row.getCell(0));

				// B - Loại câu hỏi
				String loai = getCellValue(row.getCell(1)).toUpperCase();

				// C - Độ khó
				String doKho = getCellValue(row.getCell(2)).toUpperCase();

				// D - Đáp án đúng
				String dapAnDung = getCellValue(row.getCell(3)).toUpperCase();

				// E - Đáp án A
				String dapAnA = getCellValue(row.getCell(4));

				// F - Đáp án B
				String dapAnB = getCellValue(row.getCell(5));

				// G - Đáp án C
				String dapAnC = getCellValue(row.getCell(6));

				// H - Đáp án D
				String dapAnD = getCellValue(row.getCell(7));

				// 6. Validate câu hỏi

				if (isEmpty(noiDung)) {
					throw new IllegalArgumentException("Dòng " + (rowIndex + 1) + ": Câu hỏi không được để trống");
				}

				// 7. Validate loại câu hỏi

				if (!loai.equals("TN") && !loai.equals("D") && !loai.equals("DS")) {

					throw new IllegalArgumentException("Dòng " + (rowIndex + 1) + ": Loại câu hỏi không hợp lệ [" + loai
							+ "]. Chỉ chấp nhận TN, D, DS");
				}

				// 8. Convert loại câu hỏi

				String loaiCauHoi;

				switch (loai) {

				case "TN":
					loaiCauHoi = "tracNghiem";
					break;

				case "D":
					loaiCauHoi = "dat";
					break;

				case "DS":
					loaiCauHoi = "dungSai";
					break;

				default:
					throw new IllegalArgumentException("Loại câu hỏi không hợp lệ");
				}

				// 9. Convert độ khó

				int trangThai;

				switch (doKho) {

				case "DE":
					trangThai = 0;
					break;

				case "TRUNGBINH":
					trangThai = 1;
					break;

				case "KHO":
					trangThai = 2;
					break;

				default:
					throw new IllegalArgumentException("Dòng " + (rowIndex + 1) + ": Độ khó không hợp lệ [" + doKho
							+ "]. Chỉ chấp nhận DE, TRUNGBINH, KHO");
				}

				// 10. Tạo CauHoi

				CauHoi cauHoi = new CauHoi();

				cauHoi.setNoiDung(noiDung);
				cauHoi.setLoaiCauHoi(loaiCauHoi);

				// Thứ tự câu hỏi
				cauHoi.setThuTu(rowIndex);

				// Độ khó
				cauHoi.setTrangThai(trangThai);

				// Quy trình
				cauHoi.setQuyTrinh(quyTrinh);

				// 11. Tạo danh sách đáp án

				List<DapAn> dapAns = new ArrayList<>();

				// TRẮC NGHIỆM

				if (loai.equals("TN")) {

					if (isEmpty(dapAnA) || isEmpty(dapAnB) || isEmpty(dapAnC) || isEmpty(dapAnD)) {

						throw new IllegalArgumentException(
								"Dòng " + (rowIndex + 1) + ": Câu hỏi TN phải có đủ 4 đáp án");
					}

					dapAns.add(createDapAn(dapAnA, 1, cauHoi));

					dapAns.add(createDapAn(dapAnB, 2, cauHoi));

					dapAns.add(createDapAn(dapAnC, 3, cauHoi));

					dapAns.add(createDapAn(dapAnD, 4, cauHoi));
				}

				// ĐẠT / KHÔNG ĐẠT

				else if (loai.equals("D")) {

					if (isEmpty(dapAnA) || isEmpty(dapAnB)) {

						throw new IllegalArgumentException(
								"Dòng " + (rowIndex + 1) + ": Câu hỏi D phải có đáp án A và B");
					}

					dapAns.add(createDapAn(dapAnA, 1, cauHoi));

					dapAns.add(createDapAn(dapAnB, 2, cauHoi));
				}

				// ĐÚNG / SAI

				else if (loai.equals("DS")) {

					if (isEmpty(dapAnA) || isEmpty(dapAnB)) {

						throw new IllegalArgumentException(
								"Dòng " + (rowIndex + 1) + ": Câu hỏi DS phải có đáp án A và B");
					}

					// Chỉ lấy A và B
					// Bỏ qua C và D trong Excel

					dapAns.add(createDapAn(dapAnA, 1, cauHoi));

					dapAns.add(createDapAn(dapAnB, 2, cauHoi));
				}

				// 12. Xác định đáp án đúng

				int indexDapAnDung = parseDapAnDung(dapAnDung, dapAns.size());

				// 13. Lưu câu hỏi

				CauHoi savedCauHoi = cauHoiRepository.save(cauHoi);

				// 14. Gán quan hệ câu hỏi

				for (DapAn dapAn : dapAns) {
					dapAn.setCauHoi(savedCauHoi);
				}

				// 15. Lưu đáp án

				List<DapAn> savedDapAns = dapAnRepository.saveAll(dapAns);

				// 16. Gán đáp án đúng

				savedCauHoi.setDapAnDung(savedDapAns.get(indexDapAnDung));

				// 17. Lưu lại câu hỏi

				cauHoiRepository.save(savedCauHoi);
			}
		}
	}

	private DapAn createDapAn(String noiDung, int thuTu, CauHoi cauHoi) {

		DapAn dapAn = new DapAn();

		dapAn.setNoiDung(noiDung.trim());
		dapAn.setThuTu(thuTu);
		dapAn.setCauHoi(cauHoi);

		return dapAn;
	}

	private String getCellValue(Cell cell) {

		if (cell == null) {
			return "";
		}

		DataFormatter formatter = new DataFormatter();

		return formatter.formatCellValue(cell).trim();
	}

	private boolean isEmpty(String value) {

		return value == null || value.trim().isEmpty();
	}

	private boolean isRowEmpty(Row row) {

		if (row == null) {
			return true;
		}

		DataFormatter formatter = new DataFormatter();

		for (int i = 0; i < 8; i++) {

			Cell cell = row.getCell(i);

			if (cell != null && !formatter.formatCellValue(cell).trim().isEmpty()) {

				return false;
			}
		}

		return true;
	}

	private int parseDapAnDung(String value, int soLuongDapAn) {

		if (isEmpty(value)) {

			throw new IllegalArgumentException("Đáp án đúng không được để trống");
		}

		int index;

		switch (value.trim().toUpperCase()) {

		case "A":
			index = 0;
			break;

		case "B":
			index = 1;
			break;

		case "C":
			index = 2;
			break;

		case "D":
			index = 3;
			break;

		default:
			throw new IllegalArgumentException("Đáp án đúng không hợp lệ: " + value);
		}

		// Ví dụ câu DS chỉ có A/B
		// nhưng Excel lại ghi C/D
		if (index >= soLuongDapAn) {

			throw new IllegalArgumentException("Đáp án " + value + " không tồn tại đối với loại câu hỏi này");
		}

		return index;
	}

	@Override
	public List<CauHoi> findByKP(String khoaPhongId) {
		// TODO Auto-generated method stub
		return cauHoiRepository.findByKP(khoaPhongId);
	}

}