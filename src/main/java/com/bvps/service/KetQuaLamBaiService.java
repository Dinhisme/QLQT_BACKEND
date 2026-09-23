package com.bvps.service;

import java.util.List;

import com.bvps.model.KetQuaLamBai;

public interface KetQuaLamBaiService {

	KetQuaLamBai findById(Integer id);
	
	KetQuaLamBai duyet(Integer id);
	
	KetQuaLamBai chinhSuaDiem(Integer id, Integer diemMoi);
	
	KetQuaLamBai tuChoi(Integer id);
	
	KetQuaLamBai moLai(Integer id);
	
	KetQuaLamBai luuThoiGian(Integer id, Integer timeLeft);

	List<KetQuaLamBai> findAll();

	/**
	 * Bắt đầu làm bài: tạo KetQuaLamBai và insert sẵn KetQuaChiTiet rỗng cho từng
	 * câu hỏi
	 */
	KetQuaLamBai batDauLamBai(Integer baiKiemTraId, Integer nguoiDungId);

	/** Lưu đáp án người dùng chọn cho 1 câu */
	void traLoi(Integer ketQuaId, Integer cauHoiId, Integer dapAnChonId);

	/** Nộp bài: chấm điểm tự động và cập nhật tổng điểm */
	KetQuaLamBai nopBai(Integer ketQuaId);

	List<KetQuaLamBai> findByNguoiDungId(Integer nguoiDungId);

	List<KetQuaLamBai> findByBaiKiemTraId(Integer baiKiemTraId);

	/** Bảng điểm của 1 bài kiểm tra (sắp xếp điểm cao → thấp) */
	List<KetQuaLamBai> getBangDiem(Integer baiKiemTraId);

	Double getAvgDiem(Integer baiKiemTraId);

	KetQuaLamBai findBaiDangLam(Integer baiKiemTraId, Integer nguoiDungId);
	
	Integer soLuongCauDaLam(Integer ketQuaId);
	
	List<KetQuaLamBai> findByKhoaPhongId(String khoaPhongId);
}
