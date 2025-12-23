package github.WTFc.service.impl;

import github.WTFc.entity.Patient;
import github.WTFc.entity.Treatment;
import github.WTFc.entity.ClinicRoom;
import github.WTFc.entity.Employee;
import github.WTFc.mapper.PatientMapper;
import github.WTFc.service.PatientService;
import github.WTFc.service.TreatmentService;
import github.WTFc.service.ClinicRoomService;
import github.WTFc.service.EmployeeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 患者业务层实现
 * 修复点：
 * 1. 所有调用的方法均有对应的接口定义
 * 2. Mapper参数添加@Param注解，避免MyBatis绑定错误
 * 3. 保持原有业务逻辑不变，仅修复编译错误
 */
@Service
@Slf4j
public class PatientServiceImpl implements PatientService {

    @Autowired
    private PatientMapper patientMapper;
    @Autowired
    private TreatmentService treatmentService;
    @Autowired
    private ClinicRoomService clinicRoomService;
    @Autowired
    private EmployeeService employeeService;

    @Override
    public List<Patient> findAll() {
        log.info("查询所有患者信息");
        return patientMapper.findAll();
    }

    @Override
    public Patient findById(Integer id) {
        if (id == null) {
            log.warn("查询患者时ID为空");
            return null;
        }
        log.info("查询ID为{}的患者信息", id);
        return patientMapper.findById(id);
    }

    @Override
    @Transactional
    public void addPatient(Patient patient) {
        if (patient == null) {
            log.error("新增患者时参数为空");
            throw new IllegalArgumentException("患者信息不能为空");
        }
        patient.setRegisterTime(LocalDateTime.now());
        log.info("新增患者：{}", patient.getName());
        patientMapper.insert(patient);
    }

    @Override
    @Transactional
    public void updatePatient(Patient patient) {
        if (patient == null || patient.getId() == null) {
            log.error("更新患者时参数无效：{}", patient);
            throw new IllegalArgumentException("患者ID不能为空");
        }
        if (findById(patient.getId()) == null) {
            log.error("更新患者失败，ID{}不存在", patient.getId());
            throw new RuntimeException("患者不存在");
        }
        log.info("更新患者ID：{}", patient.getId());
        patientMapper.update(patient);
    }

    @Override
    @Transactional
    public void deletePatient(Integer id) {
        if (id == null) {
            log.error("删除患者时ID为空");
            throw new IllegalArgumentException("患者ID不能为空");
        }
        if (findById(id) == null) {
            log.error("删除患者失败，ID{}不存在", id);
            throw new RuntimeException("患者不存在");
        }
        log.info("删除患者ID：{}", id);
        patientMapper.delete(id);
    }

    @Override
    public List<Patient> searchPatients(String name, String phone, String idCard,
                                        String clinicRoomNo, String treatmentTime) {
        log.info("多条件查询患者：name={}, phone={}", name, phone);
        return patientMapper.searchPatients(name, phone, idCard, clinicRoomNo, treatmentTime);
    }

    @Override
    @Transactional
    public boolean registerPatientVisit(Integer patientId, Integer departmentId, String clinicRoomNo) {
        // 1. 参数校验
        if (patientId == null || departmentId == null ||
                clinicRoomNo == null || clinicRoomNo.trim().isEmpty()) {
            log.warn("就诊登记参数不全：patientId={}, deptId={}, roomNo={}",
                    patientId, departmentId, clinicRoomNo);
            return false;
        }

        // 2. 校验患者存在性
        Patient patient = findById(patientId);
        if (patient == null) {
            log.warn("就诊登记失败，患者ID{}不存在", patientId);
            return false;
        }

        // 3. 校验诊室属于指定科室（现在方法已存在）
        ClinicRoom clinicRoom = clinicRoomService.findByNoAndDeptId(clinicRoomNo, departmentId);
        if (clinicRoom == null) {
            log.warn("诊室{}不属于科室{}", clinicRoomNo, departmentId);
            return false;
        }

        // 4. 查询科室可用医生（需确保EmployeeService实现该方法）
        List<Employee> doctors = employeeService.findAvailableDoctors(departmentId);
        if (doctors.isEmpty()) {
            log.warn("科室{}无可用医生", departmentId);
            return false;
        }

        // 5. 创建就诊记录
        Treatment treatment = new Treatment();
        treatment.setPatientId(patientId);
        treatment.setDoctorId(doctors.get(0).getId());
        treatment.setClinicRoomId(clinicRoom.getId());
        treatment.setTreatmentTime(LocalDateTime.now());
        treatment.setStatus("待就诊");

        treatmentService.addTreatment(treatment);

        // 6. 更新医生状态为"在忙"
        Employee doctor = doctors.get(0);
        doctor.setWorkStatus("在忙");
        employeeService.updateEmployee(doctor);

        log.info("患者{}就诊登记成功，诊室{}，医生{}", patient.getName(), clinicRoomNo, doctor.getName());
        return true;
    }

    @Override
    public List<Map<String, Object>> getPatientBriefInfo() {
        log.info("查询患者简要信息");
        return patientMapper.selectPatientBriefInfo();
    }
}