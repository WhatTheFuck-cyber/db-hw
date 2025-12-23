package github.WTFc.controller;

import github.WTFc.entity.Prescription;
import github.WTFc.exception.BusinessException;
import github.WTFc.service.PrescriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 处方控制器
 */
@RestController
@RequestMapping("/api/prescriptions")
public class PrescriptionController {

    @Autowired
    private PrescriptionService prescriptionService;

    @GetMapping
    public List<Prescription> getAllPrescriptions() {
        return prescriptionService.findAll();
    }

    @GetMapping("/{id}")
    public Prescription getPrescriptionById(@PathVariable Integer id) {
        Prescription prescription = prescriptionService.findById(id);
        if (prescription == null) {
            throw new BusinessException(404, "处方不存在");
        }
        return prescription;
    }

    @GetMapping("/treatment/{treatmentId}")
    public List<Prescription> getPrescriptionsByTreatmentId(@PathVariable Integer treatmentId) {
        return prescriptionService.findByTreatmentId(treatmentId);
    }

    @PostMapping
    public Prescription createPrescription(@RequestBody Prescription prescription) {
        if (prescription.getTreatmentId() == null) {
            throw new BusinessException("就诊ID不能为空");
        }
        prescriptionService.addPrescription(prescription);
        return prescription;
    }

    @PutMapping("/{id}")
    public Prescription updatePrescription(@PathVariable Integer id, @RequestBody Prescription prescription) {
        Prescription existing = prescriptionService.findById(id);
        if (existing == null) {
            throw new BusinessException(404, "处方不存在");
        }
        prescription.setId(id);
        prescriptionService.updatePrescription(prescription);
        return prescription;
    }

    @DeleteMapping("/{id}")
    public void deletePrescription(@PathVariable Integer id) {
        Prescription existing = prescriptionService.findById(id);
        if (existing == null) {
            throw new BusinessException(404, "处方不存在");
        }
        prescriptionService.deletePrescription(id);
    }
}
