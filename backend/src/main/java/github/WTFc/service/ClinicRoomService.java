package github.WTFc.service;

import github.WTFc.entity.ClinicRoom;
import java.util.List;

/**
 * 诊室服务接口
 */
public interface ClinicRoomService {

    /**
     * 查询所有诊室
     * @return 诊室列表
     */
    List<ClinicRoom> findAll();

    /**
     * 根据ID查询诊室
     * @param id 诊室ID
     * @return 诊室信息
     */
    ClinicRoom findById(Integer id);

    /**
     * 添加诊室
     * @param clinicRoom 诊室信息
     */
    void addClinicRoom(ClinicRoom clinicRoom);

    /**
     * 更新诊室信息
     * @param clinicRoom 诊室信息
     */
    void updateClinicRoom(ClinicRoom clinicRoom);

    /**
     * 删除诊室
     * @param id 诊室ID
     */
    void deleteClinicRoom(Integer id);

    /**
     * 根据诊室编号和科室ID查询诊室（补充缺失的核心方法）
     * @param clinicRoomNo 诊室编号
     * @param departmentId 科室ID
     * @return 匹配的诊室，无则返回null
     */
    ClinicRoom findByNoAndDeptId(String clinicRoomNo, Integer departmentId);
}