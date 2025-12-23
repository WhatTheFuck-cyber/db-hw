package github.WTFc.service;

import github.WTFc.entity.Patient;
import java.util.List;
import java.util.Map;

/**
 * 患者服务层接口
 * 定义患者管理核心业务逻辑规范
 */
public interface PatientService {

    /**
     * 查询所有患者
     * @return 患者列表（非null）
     */
    List<Patient> findAll();

    /**
     * 根据ID查询患者
     * @param id 患者ID（非null）
     * @return 患者信息，不存在则返回null
     */
    Patient findById(Integer id);

    /**
     * 新增患者
     * @param patient 患者信息（含必填字段）
     * @throws IllegalArgumentException 参数无效时抛出
     */
    void addPatient(Patient patient);

    /**
     * 更新患者信息
     * @param patient 患者信息（含有效ID）
     * @throws IllegalArgumentException 参数无效时抛出
     * @throws RuntimeException 患者不存在时抛出
     */
    void updatePatient(Patient patient);

    /**
     * 删除患者
     * @param id 患者ID（非null）
     * @throws RuntimeException 患者不存在或删除失败时抛出
     */
    void deletePatient(Integer id);

    /**
     * 多条件查询患者
     * @param name 姓名（模糊）
     * @param phone 电话（模糊）
     * @param idCard 身份证号（模糊）
     * @param clinicRoomNo 诊室编号
     * @param treatmentTime 就诊时间
     * @return 符合条件的患者列表（非null）
     */
    List<Patient> searchPatients(String name, String phone, String idCard,
                                 String clinicRoomNo, String treatmentTime);

    /**
     * 患者就诊登记
     * @param patientId 患者ID
     * @param departmentId 科室ID
     * @param clinicRoomNo 诊室编号
     * @return 登记成功返回true
     */
    boolean registerPatientVisit(Integer patientId, Integer departmentId, String clinicRoomNo);

    /**
     * 获取患者简要信息（含最新就诊记录）
     * @return 简要信息列表（非null）
     */
    List<Map<String, Object>> getPatientBriefInfo();
}