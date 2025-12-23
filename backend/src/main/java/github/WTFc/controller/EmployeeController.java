package github.WTFc.controller;

import github.WTFc.entity.Employee;
import github.WTFc.exception.BusinessException;
import github.WTFc.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 员工控制器（REST接口）
 */
@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    /**
     * 查询所有员工（支持按部门、状态筛选）
     */
    @GetMapping
    public List<Employee> getAllEmployees(
            @RequestParam(required = false) Integer departmentId,
            @RequestParam(required = false) Integer status) {
        return employeeService.findAll(departmentId, status);
    }

    /**
     * 根据ID查询员工
     */
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Integer id) {
        return employeeService.findById(id);
    }

    /**
     * 新增员工（Jakarta参数校验）
     */
    @PostMapping
    public void addEmployee(@Valid @RequestBody Employee employee) {
        employeeService.addEmployee(employee);
    }

    /**
     * 更新员工（Jakarta参数校验）
     */
    @PutMapping
    public void updateEmployee(@Valid @RequestBody Employee employee) {
        if (employee.getId() == null) {
            throw new BusinessException("员工ID不能为空");
        }
        employeeService.updateEmployee(employee);
    }

    /**
     * 逻辑删除员工（离职）
     */
    @DeleteMapping("/{id}")
    public void deleteEmployee(@PathVariable Integer id) {
        employeeService.deleteEmployee(id);
    }
}