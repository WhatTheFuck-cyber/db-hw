package github.WTFc.service.impl;

import github.WTFc.entity.Appointment;
import github.WTFc.entity.Employee;
import github.WTFc.entity.Scheduling;
import github.WTFc.entity.Treatment;
import github.WTFc.mapper.AppointmentMapper;
import github.WTFc.mapper.SchedulingMapper;
import github.WTFc.mapper.TreatmentMapper;
import github.WTFc.service.EmployeeService;
import github.WTFc.service.TreatmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 就诊服务实现类
 */
@Service
public class TreatmentServiceImpl implements TreatmentService {

    @Autowired
    private TreatmentMapper treatmentMapper;

    @Autowired
    private AppointmentMapper appointmentMapper;

    @Autowired
    private SchedulingMapper schedulingMapper;

    @Autowired
    private EmployeeService employeeService;

    @Override
    public List<Treatment> findAll() {
        return treatmentMapper.findAll();
    }

    @Override
    public Treatment findById(Integer id) {
        return treatmentMapper.findById(id);
    }

    @Override
    public void addTreatment(Treatment treatment) {
        treatmentMapper.insert(treatment);
    }

    @Override
    public void updateTreatment(Treatment treatment) {
        // 获取原就诊记录
        Treatment oldTreatment = findById(treatment.getId());
        if (oldTreatment != null && oldTreatment.getDoctorId() != null) {
            // 如果状态从"就诊中"变为其他状态，将医生状态改为"空闲"
            if ("就诊中".equals(oldTreatment.getStatus()) &&
                !("就诊中".equals(treatment.getStatus()))) {
                Employee doctor = employeeService.findById(oldTreatment.getDoctorId());
                if (doctor != null && "在忙".equals(doctor.getWorkStatus())) {
                    doctor.setWorkStatus("空闲");
                    employeeService.updateEmployee(doctor);
                }
            }
        }
        treatmentMapper.update(treatment);
    }

    @Override
    public void deleteTreatment(Integer id) {
        treatmentMapper.delete(id);
    }

    @Override
    public List<Treatment> findPendingByDoctorId(Integer doctorId) {
        return treatmentMapper.findAll().stream()
                .filter(t -> doctorId.equals(t.getDoctorId()) && "就诊中".equals(t.getStatus()))
                .toList();
    }

    @Override
    public List<Map<String, Object>> findActivePatientsByDoctorId(Integer doctorId) {
        return treatmentMapper.findActivePatientsByDoctorId(doctorId);
    }

    @Override
    public boolean completeTreatment(Integer treatmentId) {
        Treatment treatment = findById(treatmentId);
        if (treatment == null) {
            return false;
        }
        // 标记为待缴费
        treatment.setStatus("待缴费");
        updateTreatment(treatment);
        return true;
    }

    @Override
    public Integer completeAppointment(Integer doctorId, Integer appointmentId, String diagnosis) {
        // 获取预约信息
        Appointment appointment = appointmentMapper.findById(appointmentId);
        if (appointment == null) {
            return null;
        }

        // 获取医生今天最近的排班，获取诊室ID
        List<Scheduling> schedulings = schedulingMapper.findByDoctorId(doctorId);
        Integer clinicRoomId = null;
        if (schedulings != null && !schedulings.isEmpty()) {
            clinicRoomId = schedulings.get(0).getClinicRoomId();
        }

        // 创建就诊记录
        Treatment treatment = new Treatment();
        treatment.setPatientId(appointment.getPatientId());
        treatment.setAppointmentId(appointmentId);
        treatment.setDoctorId(doctorId);
        treatment.setClinicRoomId(clinicRoomId);
        treatment.setTreatmentTime(LocalDateTime.now());
        treatment.setDiagnosis(diagnosis);
        treatment.setStatus("待缴费");
        treatmentMapper.insert(treatment);

        // 更新预约状态
        appointment.setStatus("待缴费");
        appointmentMapper.update(appointment);

        // 医生状态改为空闲
        Employee doctor = employeeService.findById(doctorId);
        if (doctor != null && "在忙".equals(doctor.getWorkStatus())) {
            doctor.setWorkStatus("空闲");
            employeeService.updateEmployee(doctor);
        }

        return treatment.getId();
    }
}