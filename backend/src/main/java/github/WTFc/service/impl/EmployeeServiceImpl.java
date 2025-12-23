package github.WTFc.service.impl;

import github.WTFc.entity.Department;
import github.WTFc.entity.Employee;
import github.WTFc.exception.BusinessException;
import github.WTFc.mapper.DepartmentMapper;
import github.WTFc.mapper.EmployeeMapper;
import github.WTFc.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 员工服务实现类
 */
@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeMapper employeeMapper;

    @Autowired
    private DepartmentMapper departmentMapper;

    @Override
    public List<Employee> findAll(Integer departmentId, Integer status) {
        // 简化：返回所有员工
        return employeeMapper.findAll();
    }

    @Override
    public Employee findById(Integer id) {
        if (id == null) {
            throw new BusinessException("员工ID不能为空");
        }
        Employee employee = employeeMapper.findById(id);
        if (employee == null) {
            throw new BusinessException(404, "员工不存在");
        }
        return employee;
    }

    @Override
    @Transactional
    public void addEmployee(Employee employee) {
        // 校验部门是否存在
        if (employee.getDepartmentId() != null) {
            Department department = departmentMapper.findById(employee.getDepartmentId());
            if (department == null) {
                throw new BusinessException("所属部门不存在");
            }
        }

        // 校验工号唯一性
        Employee empByNo = employeeMapper.findByJobNo(employee.getJobNo().trim());
        if (empByNo != null) {
            throw new BusinessException("工号已存在");
        }

        // 设置默认值
        if (employee.getWorkStatus() == null) {
            employee.setWorkStatus("空闲");
        }
        if (employee.getSchedulingPermission() == null) {
            employee.setSchedulingPermission(0);
        }

        employeeMapper.insert(employee);
    }

    @Override
    @Transactional
    public void updateEmployee(Employee employee) {
        // 校验员工是否存在
        Employee existEmp = employeeMapper.findById(employee.getId());
        if (existEmp == null) {
            throw new BusinessException(404, "员工不存在，无法更新");
        }

        // 校验部门是否存在
        if (employee.getDepartmentId() != null) {
            Department department = departmentMapper.findById(employee.getDepartmentId());
            if (department == null) {
                throw new BusinessException("所属部门不存在");
            }
        }

        // 校验工号唯一性（排除自身）
        Employee empByNo = employeeMapper.findByJobNo(employee.getJobNo().trim());
        if (empByNo != null && !empByNo.getId().equals(employee.getId())) {
            throw new BusinessException("工号已存在");
        }

        employeeMapper.update(employee);
    }

    @Override
    @Transactional
    public void deleteEmployee(Integer id) {
        // 校验员工是否存在
        Employee existEmp = employeeMapper.findById(id);
        if (existEmp == null) {
            throw new BusinessException(404, "员工不存在，无法删除");
        }

        employeeMapper.delete(id);
    }

    @Override
    public List<Employee> findAvailableDoctors(Integer departmentId) {
        return employeeMapper.findAvailableDoctors(departmentId);
    }
}
