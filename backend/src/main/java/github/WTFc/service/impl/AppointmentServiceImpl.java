package github.WTFc.service.impl;

import github.WTFc.entity.Appointment;
import github.WTFc.mapper.AppointmentMapper;
import github.WTFc.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 预约服务实现类
 */
@Service
public class AppointmentServiceImpl implements AppointmentService {

    @Autowired
    private AppointmentMapper appointmentMapper;

    @Override
    public Appointment createAppointment(Appointment appointment) {
        // 生成凭证号：APP + 日期(YYYYMMDD) + 3位序号
        String dateStr = LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd"));
        String voucherNo = "APP" + dateStr + String.format("%03d", (int)(Math.random() * 1000));
        appointment.setVoucherNo(voucherNo);

        // 自动填充默认值
        appointment.setCreateTime(LocalDateTime.now());
        appointment.setStatus(Appointment.STATUS_PENDING); // 默认待就诊
        appointmentMapper.insert(appointment);
        return appointment;
    }

    @Override
    public List<Appointment> getAllAppointments() {
        return appointmentMapper.findAll();
    }

    // 修复：直接调用findById，不再查全部再过滤（性能优化）
    @Override
    public Appointment getAppointmentById(int id) {
        return appointmentMapper.findById(id);
    }

    @Override
    public Appointment updateAppointment(int id, Appointment appointment) {
        Appointment existingAppointment = getAppointmentById(id);
        if (existingAppointment != null) {
            appointment.setId(id); // 确保ID一致
            appointmentMapper.update(appointment);
            return appointment;
        }
        return null;
    }

    @Override
    public boolean deleteAppointment(int id) {
        Appointment existingAppointment = getAppointmentById(id);
        if (existingAppointment != null) {
            appointmentMapper.delete(id);
            return true;
        }
        return false;
    }

    @Override
    public List<Appointment> searchAppointments(Integer patientId, Integer departmentId, String phone, String status, String startTime, String endTime) {
        return appointmentMapper.searchAppointments(patientId, departmentId, phone, status, startTime, endTime);
    }

    // 核验预约：待就诊 → 就诊中（不创建就诊记录）
    @Override
    public boolean verifyAppointment(int id) {
        Appointment appointment = appointmentMapper.findById(id);
        // 仅允许待就诊 → 就诊中
        if (appointment != null && Appointment.STATUS_PENDING.equals(appointment.getStatus())) {
            appointment.setStatus(Appointment.STATUS_IN_PROGRESS);
            appointmentMapper.update(appointment);
            return true;
        }
        return false;
    }

    @Override
    public boolean cancelAppointment(int id) {
        Appointment appointment = appointmentMapper.findById(id);
        // 修复：仅允许取消“待就诊”状态的预约
        if (appointment != null && Appointment.STATUS_PENDING.equals(appointment.getStatus())) {
            appointment.setStatus(Appointment.STATUS_CANCELLED);
            appointmentMapper.update(appointment);
            return true;
        }
        return false;
    }

    @Override
    public boolean finishAppointment(int id) {
        Appointment appointment = appointmentMapper.findById(id);
        // 修复：仅允许完成“就诊中”状态的预约
        if (appointment != null && Appointment.STATUS_IN_PROGRESS.equals(appointment.getStatus())) {
            appointment.setStatus(Appointment.STATUS_COMPLETED);
            appointmentMapper.update(appointment);
            return true;
        }
        return false;
    }
}