package github.WTFc.controller;

import github.WTFc.entity.Appointment;
import github.WTFc.exception.BusinessException;
import github.WTFc.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    // 创建预约
    @PostMapping
    public ResponseEntity<Appointment> createAppointment(@RequestBody Appointment appointment) {
        // 修复：使用Lombok生成的getter方法（Appointment的@Data已生成）
        if (appointment.getPatientId() == null || appointment.getDepartmentId() == null) {
            throw new BusinessException("患者ID和科室ID不能为空");
        }
        Appointment createdAppointment = appointmentService.createAppointment(appointment);
        return new ResponseEntity<>(createdAppointment, HttpStatus.CREATED);
    }

    // 获取所有预约
    @GetMapping
    public ResponseEntity<List<Appointment>> getAllAppointments() {
        List<Appointment> appointments = appointmentService.getAllAppointments();
        return new ResponseEntity<>(appointments, HttpStatus.OK);
    }

    // 根据ID获取预约
    @GetMapping("/{id}")
    public ResponseEntity<Appointment> getAppointmentById(@PathVariable int id) {
        Appointment appointment = appointmentService.getAppointmentById(id);
        if (appointment == null) {
            throw new BusinessException(404, "预约不存在");
        }
        return new ResponseEntity<>(appointment, HttpStatus.OK);
    }

    // 更新预约
    @PutMapping("/{id}")
    public ResponseEntity<Appointment> updateAppointment(@PathVariable int id, @RequestBody Appointment appointment) {
        Appointment updatedAppointment = appointmentService.updateAppointment(id, appointment);
        if (updatedAppointment == null) {
            throw new BusinessException(404, "预约不存在");
        }
        return new ResponseEntity<>(updatedAppointment, HttpStatus.OK);
    }

    // 删除预约
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAppointment(@PathVariable int id) {
        boolean deleted = appointmentService.deleteAppointment(id);
        if (!deleted) {
            throw new BusinessException(404, "预约不存在");
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    // 多条件查询预约
    @GetMapping("/search")
    public ResponseEntity<List<Appointment>> searchAppointments(
            @RequestParam(required = false) Integer patientId,
            @RequestParam(required = false) Integer departmentId,
            @RequestParam(required = false) String phone,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String startTime,
            @RequestParam(required = false) String endTime) {
        List<Appointment> appointments = appointmentService.searchAppointments(patientId, departmentId, phone, status, startTime, endTime);
        return new ResponseEntity<>(appointments, HttpStatus.OK);
    }

    // 预约核验/确认
    @PostMapping("/{id}/verify")
    public ResponseEntity<String> verifyAppointment(@PathVariable int id) {
        boolean result = appointmentService.verifyAppointment(id);
        if (!result) {
            throw new BusinessException(404, "预约不存在或已处理");
        }
        return ResponseEntity.ok("预约已核验并转为就诊");
    }

    // 取消预约
    @PostMapping("/{id}/cancel")
    public ResponseEntity<String> cancelAppointment(@PathVariable int id) {
        boolean result = appointmentService.cancelAppointment(id);
        if (!result) {
            throw new BusinessException(404, "预约不存在或已处理");
        }
        return ResponseEntity.ok("预约已取消");
    }

    // 完成预约
    @PostMapping("/{id}/finish")
    public ResponseEntity<String> finishAppointment(@PathVariable int id) {
        boolean result = appointmentService.finishAppointment(id);
        // 修复：统一抛BusinessException，不再返回NOT_FOUND
        if (!result) {
            throw new BusinessException(404, "预约不存在或已处理");
        }
        return ResponseEntity.ok("预约已完成");
    }
}