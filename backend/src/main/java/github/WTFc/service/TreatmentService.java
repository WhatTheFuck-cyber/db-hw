package github.WTFc.service;

import github.WTFc.entity.Treatment;
import java.util.List;
import java.util.Map;

/**
 * 就诊服务接口
 */
public interface TreatmentService {

    /**
     * 查询所有就诊记录
     * @return 就诊记录列表
     */
    List<Treatment> findAll();

    /**
     * 根据ID查询就诊记录
     * @param id 就诊记录ID
     * @return 就诊记录信息
     */
    Treatment findById(Integer id);

    /**
     * 添加就诊记录
     * @param treatment 就诊记录信息
     */
    void addTreatment(Treatment treatment);

    /**
     * 更新就诊记录信息
     * @param treatment 就诊记录信息
     */
    void updateTreatment(Treatment treatment);

    /**
     * 删除就诊记录
     * @param id 就诊记录ID
     */
    void deleteTreatment(Integer id);

    /**
     * 根据医生ID查询待诊患者
     * @param doctorId 医生ID
     * @return 待诊患者列表
     */
    List<Treatment> findPendingByDoctorId(Integer doctorId);

    /**
     * 查询医生当前就诊中的患者（包含患者信息）
     * @param doctorId 医生ID
     * @return 患者信息列表
     */
    List<Map<String, Object>> findActivePatientsByDoctorId(Integer doctorId);

    /**
     * 完成就诊（标记为待缴费，医生状态变空闲）
     * @param treatmentId 就诊记录ID
     * @return 是否成功
     */
    boolean completeTreatment(Integer treatmentId);

    /**
     * 从预约完成就诊（创建treatment记录，更新appointment状态）
     * @param doctorId 医生ID
     * @param appointmentId 预约ID
     * @param diagnosis 诊断结果
     * @return 创建的treatment记录ID
     */
    Integer completeAppointment(Integer doctorId, Integer appointmentId, String diagnosis);
}