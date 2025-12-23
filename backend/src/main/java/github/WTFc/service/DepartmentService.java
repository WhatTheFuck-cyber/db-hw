
package github.WTFc.service;

import github.WTFc.entity.Department;
import java.util.List;

/**
 * 科室服务接口
 */
public interface DepartmentService {

    /**
     * 查询所有科室
     * @return 科室列表
     */
    List<Department> findAll();

    /**
     * 根据ID查询科室
     * @param id 科室ID
     * @return 科室信息
     */
    Department findById(Integer id);

    /**
     * 添加科室
     * @param department 科室信息
     */
    void addDepartment(Department department);

    /**
     * 更新科室信息
     * @param department 科室信息
     */
    void updateDepartment(Department department);

    /**
     * 删除科室
     * @param id 科室ID
     */
    void deleteDepartment(Integer id);

    /**
     * 查询科室下所有医生
     */
    List<String> findDoctorsByDepartmentId(Integer departmentId);

    /**
     * 查询科室下所有诊室
     */
    List<String> findClinicRoomsByDepartmentId(Integer departmentId);
}