package com.bvps.service;

import java.util.List;

import com.bvps.model.BaiKiemTra;

public interface BaiKiemTraService {
 
    List<BaiKiemTra> findAll();
 
    BaiKiemTra findById(Integer id);

	BaiKiemTra save(BaiKiemTra baiKiemTra);
 
    BaiKiemTra update(Integer id, BaiKiemTra baiKiemTra);
 
    void delete(Integer id);
 
    List<BaiKiemTra> findByTrangThai(Integer trangThai);
 
    List<BaiKiemTra> findByTen(String ten);
 
    /** Thêm quy trình vào bài kiểm tra */
    void addQuyTrinh(Integer baiKiemTraId, Integer quyTrinhId, Integer thuTu);
 
    /** Xóa quy trình khỏi bài kiểm tra */
    void removeQuyTrinh(Integer baiKiemTraId, Integer quyTrinhId);
 
    /** Danh sách bài chưa làm của người dùng */
    List<BaiKiemTra> findChuaLamByNguoiDungId(Integer nguoiDungId);
}