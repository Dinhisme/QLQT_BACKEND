package com.bvps.service.impl;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bvps.model.DapAn;
import com.bvps.repository.DapAnRepository;
import com.bvps.service.DapAnService;

import java.util.List;
 
@Service
@RequiredArgsConstructor
public class DapAnServiceImpl implements DapAnService {
 
	@Autowired
    private DapAnRepository dapAnRepository;
 
    @Override
    public List<DapAn> findByCauHoiId(Integer cauHoiId) {
        return dapAnRepository.findByCauHoi_IdOrderByThuTu(cauHoiId);
    }
 
    @Override
    public DapAn findById(Integer id) {
        return dapAnRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Không tìm thấy đáp án với id: " + id));
    }
 
    @Override
    @Transactional
    public DapAn save(DapAn dapAn) {
        return dapAnRepository.save(dapAn);
    }
 
    @Override
    @Transactional
    public DapAn update(Integer id, DapAn dapAn) {
        DapAn existing = findById(id);
        existing.setNoiDung(dapAn.getNoiDung());
        existing.setThuTu(dapAn.getThuTu());
        return dapAnRepository.save(existing);
    }
 
    @Override
    @Transactional
    public void delete(Integer id) {
        DapAn existing = findById(id);
        dapAnRepository.delete(existing);
    }
 
    @Override
    @Transactional
    public void deleteByCauHoiId(Integer cauHoiId) {
        dapAnRepository.deleteByCauHoi_Id(cauHoiId);
    }
}
 