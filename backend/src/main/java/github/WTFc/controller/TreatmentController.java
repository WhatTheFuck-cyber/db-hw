package github.WTFc.controller;

import github.WTFc.entity.Treatment;
import github.WTFc.exception.BusinessException;
import github.WTFc.service.TreatmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 就诊控制器
 */
@RestController
@RequestMapping("/api/treatments")
public class TreatmentController {

    @Autowired
    private TreatmentService treatmentService;

    @GetMapping
    public List<Treatment> getAllTreatments() {
        return treatmentService.findAll();
    }

    @GetMapping("/{id}")
    public Treatment getTreatmentById(@PathVariable Integer id) {
        Treatment treatment = treatmentService.findById(id);
        if (treatment == null) {
            throw new BusinessException(404, "就诊记录不存在");
        }
        return treatment;
    }

    /**
     * 获取医生的待诊患者列表
     */
    @GetMapping("/doctor/{doctorId}/pending")
    public List<Treatment> getPendingPatientsByDoctor(@PathVariable Integer doctorId) {
        return treatmentService.findPendingByDoctorId(doctorId);
    }

    /**
     * 获取医生当前就诊中的患者（包含患者信息）
     */
    @GetMapping("/doctor/{doctorId}/active")
    public List<Map<String, Object>> getActivePatientsByDoctor(@PathVariable Integer doctorId) {
        return treatmentService.findActivePatientsByDoctorId(doctorId);
    }

    /**
     * 完成就诊（标记为待缴费，医生状态变空闲）
     */
    @PostMapping("/{id}/complete")
    public ResponseEntity<String> completeTreatment(@PathVariable Integer id) {
        boolean success = treatmentService.completeTreatment(id);
        if (!success) {
            throw new BusinessException(404, "就诊记录不存在");
        }
        return ResponseEntity.ok("就诊已完成，请患者前往缴费");
    }

    /**
     * 从预约完成就诊（创建treatment记录）
     */
    @PostMapping("/complete-appointment")
    public ResponseEntity<Map<String, Object>> completeAppointment(
            @RequestParam Integer doctorId,
            @RequestParam Integer appointmentId,
            @RequestParam(required = false) String diagnosis) {
        Integer treatmentId = treatmentService.completeAppointment(doctorId, appointmentId, diagnosis);
        if (treatmentId == null) {
            throw new BusinessException(404, "预约不存在");
        }
        return ResponseEntity.ok(Map.of("treatmentId", treatmentId, "message", "就诊已完成，请患者前往缴费"));
    }

    @PostMapping
    public Treatment createTreatment(@RequestBody Treatment treatment) {
        treatmentService.addTreatment(treatment);
        return treatment;
    }

    @PutMapping("/{id}")
    public Treatment updateTreatment(@PathVariable Integer id, @RequestBody Treatment treatment) {
        Treatment existing = treatmentService.findById(id);
        if (existing == null) {
            throw new BusinessException(404, "就诊记录不存在");
        }
        treatment.setId(id);
        treatmentService.updateTreatment(treatment);
        return treatment;
    }

    @DeleteMapping("/{id}")
    public void deleteTreatment(@PathVariable Integer id) {
        Treatment existing = treatmentService.findById(id);
        if (existing == null) {
            throw new BusinessException(404, "就诊记录不存在");
        }
        treatmentService.deleteTreatment(id);
    }
}
