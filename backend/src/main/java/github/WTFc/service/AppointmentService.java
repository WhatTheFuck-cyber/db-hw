package github.WTFc.service;

import github.WTFc.entity.Appointment;
import java.util.List;

/**
 * 预约服务接口
 * 定义预约的核心业务操作
 */
public interface AppointmentService {

    /**
     * 创建预约（自动填充创建时间、默认状态）
     * @param appointment 预约信息（patientId/departmentId必填）
     * @return 创建后的预约（含ID）
     */
    Appointment createAppointment(Appointment appointment);

    /**
     * 查询所有预约
     * @return 预约列表
     */
    List<Appointment> getAllAppointments();

    /**
     * 根据ID查询预约
     * @param id 预约ID
     * @return 预约信息（无则返回null）
     */
    Appointment getAppointmentById(int id);

    /**
     * 更新预约
     * @param id 预约ID
     * @param appointment 新的预约信息
     * @return 更新后的预约（无则返回null）
     */
    Appointment updateAppointment(int id, Appointment appointment);

    /**
     * 删除预约
     * @param id 预约ID
     * @return 成功返回true，失败返回false
     */
    boolean deleteAppointment(int id);

    /**
     * 多条件查询预约
     * @param patientId 患者ID（可选）
     * @param departmentId 科室ID（可选）
     * @param phone 患者手机号（可选）
     * @param status 预约状态（可选）
     * @param startTime 开始时间（格式：yyyy-MM-dd HH:mm，可选）
     * @param endTime 结束时间（格式：yyyy-MM-dd HH:mm，可选）
     * @return 符合条件的预约列表
     */
    List<Appointment> searchAppointments(Integer patientId, Integer departmentId, String phone, String status, String startTime, String endTime);

    /**
     * 核验预约（待就诊 → 就诊中，并生成就诊记录）
     * @param id 预约ID
     * @return 成功返回true，失败返回false
     */
    boolean verifyAppointment(int id);

    /**
     * 取消预约（仅允许待就诊状态）
     * @param id 预约ID
     * @return 成功返回true，失败返回false
     */
    boolean cancelAppointment(int id);

    /**
     * 完成预约（仅允许就诊中状态）
     * @param id 预约ID
     * @return 成功返回true，失败返回false
     */
    boolean finishAppointment(int id);
}