package com.bvps.service;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.bvps.model.CauHoi;
import com.bvps.model.DapAn;
import com.bvps.model.QuyTrinh;

public interface CauHoiService {

	List<CauHoi> findAll();

	CauHoi findById(Integer id);

	/**
	 * Tạo câu hỏi kèm danh sách đáp án và chỉ định đáp án đúng.
	 *
	 * @param cauHoi         entity câu hỏi
	 * @param dapAns         danh sách đáp án
	 * @param indexDapAnDung vị trí (0-based) của đáp án đúng trong danh sách
	 */
	CauHoi saveWithDapAn(CauHoi cauHoi, List<DapAn> dapAns, int indexDapAnDung);

	CauHoi updateWithDapAn(CauHoi cauHoi, List<DapAn> dapAns, int indexDapAnDung);

	void delete(Integer id);

	List<CauHoi> findByQuyTrinhId(Integer quyTrinhId);

	List<CauHoi> findByBaiKiemTraId(Integer baiKiemTraId);

	/** Cập nhật đáp án đúng của câu hỏi */
	CauHoi setDapAnDung(Integer cauHoiId, Integer dapAnId);

	void importExcel(QuyTrinh quyTrinh, MultipartFile file) throws IOException;

	CauHoi saoChep(Integer id);
	
	List<CauHoi> findByKP(String khoaPhongId);
}
