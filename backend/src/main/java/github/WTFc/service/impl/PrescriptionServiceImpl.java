package github.WTFc.service.impl;

import github.WTFc.entity.Prescription;
import github.WTFc.mapper.PrescriptionMapper;
import github.WTFc.service.PrescriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 处方服务实现类
 */
@Service
public class PrescriptionServiceImpl implements PrescriptionService {

    @Autowired
    private PrescriptionMapper prescriptionMapper;

    @Override
    public List<Prescription> findAll() {
        return prescriptionMapper.findAll();
    }

    @Override
    public Prescription findById(Integer id) {
        return prescriptionMapper.findAll().stream()
                .filter(prescription -> prescription.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void addPrescription(Prescription prescription) {
        prescriptionMapper.insert(prescription);
    }

    @Override
    public void updatePrescription(Prescription prescription) {
        prescriptionMapper.update(prescription);
    }

    @Override
    public void deletePrescription(Integer id) {
        prescriptionMapper.delete(id);
    }

    @Override
    public List<Prescription> findByTreatmentId(Integer treatmentId) {
        return prescriptionMapper.findByTreatmentId(treatmentId);
    }
}