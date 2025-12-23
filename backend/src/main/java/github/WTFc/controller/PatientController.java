package github.WTFc.controller;

import github.WTFc.exception.BusinessException;
import github.WTFc.entity.Patient;
import github.WTFc.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 患者控制器
 */
@RestController
@RequestMapping("/api/patients")
public class PatientController {

    @Autowired
    private PatientService patientService;

    @GetMapping
    public List<Patient> getAllPatients() {
        return patientService.findAll();
    }

    @GetMapping("/{id}")
    public Patient getPatientById(@PathVariable Integer id) {
        Patient patient = patientService.findById(id);
        if (patient == null) {
            throw new BusinessException(404, "患者不存在");
        }
        return patient;
    }

    @PostMapping
    public Patient addPatient(@RequestBody Patient patient) {
        if (patient.getName() == null || patient.getName().trim().isEmpty()) {
            throw new BusinessException("患者姓名不能为空");
        }
        patientService.addPatient(patient);
        // 返回创建的患者（包含自动生成的ID）
        return patientService.searchPatients(patient.getName(), null, patient.getIdCard(), null, null).get(0);
    }

    @PutMapping
    public void updatePatient(@RequestBody Patient patient) {
        if (patient.getId() == null) {
            throw new BusinessException("患者ID不能为空");
        }
        patientService.updatePatient(patient);
    }

    @DeleteMapping("/{id}")
    public void deletePatient(@PathVariable Integer id) {
        Patient patient = patientService.findById(id);
        if (patient == null) {
            throw new BusinessException(404, "患者不存在");
        }
        patientService.deletePatient(id);
    }

    // 多条件查询患者
    @GetMapping("/search")
    public List<Patient> searchPatients(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String phone,
            @RequestParam(required = false) String idCard,
            @RequestParam(required = false) String clinicRoomNo,
            @RequestParam(required = false) String treatmentTime) {
        return patientService.searchPatients(name, phone, idCard, clinicRoomNo, treatmentTime);
    }

    // 门诊就诊登记：新增就诊信息
    @PostMapping("/register-visit")
    public boolean registerPatientVisit(@RequestParam Integer patientId,
                                        @RequestParam Integer departmentId,
                                        @RequestParam String clinicRoomNo) {
        if (patientId == null || departmentId == null || clinicRoomNo == null || clinicRoomNo.trim().isEmpty()) {
            throw new BusinessException("就诊登记信息不能为空");
        }
        boolean result = patientService.registerPatientVisit(patientId, departmentId, clinicRoomNo);
        if (!result) {
            throw new BusinessException(500, "登记失败");
        }
        return true;
    }

    /**
     * 查询患者简要信息（前台工作人员使用）
     * @return 患者简要信息列表
     */
    @GetMapping("/brief-info")
    public List<Map<String, Object>> getPatientBriefInfo() {
        return patientService.getPatientBriefInfo();
    }
}