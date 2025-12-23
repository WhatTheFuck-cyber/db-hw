package github.WTFc.service;

import github.WTFc.entity.Employee;
import java.util.List;

/**
 * 员工服务接口
 */
public interface EmployeeService {
    /**
     * 查询所有员工（支持筛选）
     */
    List<Employee> findAll(Integer departmentId, Integer status);

    /**
     * 根据ID查询员工
     */
    Employee findById(Integer id);

    /**
     * 新增员工
     */
    void addEmployee(Employee employee);

    /**
     * 更新员工
     */
    void updateEmployee(Employee employee);

    /**
     * 逻辑删除员工（离职）
     */
    void deleteEmployee(Integer id);

    /**
     * 查询指定科室的可用医生
     * @param departmentId 科室ID
     * @return 可用医生列表，无则返回空列表
     */
    List<Employee> findAvailableDoctors(Integer departmentId);
}