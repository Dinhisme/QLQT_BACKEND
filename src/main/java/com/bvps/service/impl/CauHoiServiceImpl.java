package com.bvps.service.impl;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bvps.model.CauHoi;
import com.bvps.model.DapAn;
import com.bvps.repository.CauHoiRepository;
import com.bvps.repository.DapAnRepository;
import com.bvps.service.CauHoiService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CauHoiServiceImpl implements CauHoiService {

	@Autowired
	private CauHoiRepository cauHoiRepository;
	
	@Autowired
	private DapAnRepository dapAnRepository;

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
	public CauHoi update(Integer id, CauHoi cauHoi) {
		CauHoi existing = findById(id);
		existing.setNoiDung(cauHoi.getNoiDung());
		existing.setLoaiCauHoi(cauHoi.getLoaiCauHoi());
		existing.setThuTu(cauHoi.getThuTu());
		existing.setTrangThai(cauHoi.getTrangThai());
		return cauHoiRepository.save(existing);
	}

	@Override
	@Transactional
	public void delete(Integer id) {
		CauHoi existing = findById(id);
		cauHoiRepository.delete(existing);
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
}