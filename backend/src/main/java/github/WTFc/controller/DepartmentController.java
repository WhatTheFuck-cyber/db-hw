package github.WTFc.controller;

import github.WTFc.exception.BusinessException;
import github.WTFc.entity.Department;
import github.WTFc.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 科室控制器
 */
@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @GetMapping
    public List<Department> getAllDepartments() {
        return departmentService.findAll();
    }

    @GetMapping("/{id}")
    public Department getDepartmentById(@PathVariable Integer id) {
        Department department = departmentService.findById(id);
        if (department == null) {
            throw new BusinessException(404, "科室不存在");
        }
        return department;
    }

    @PostMapping
    public void addDepartment(@RequestBody Department department) {
        if (department.getName() == null || department.getName().trim().isEmpty()) {
            throw new BusinessException("科室名称不能为空");
        }
        departmentService.addDepartment(department);
    }

    @PutMapping
    public void updateDepartment(@RequestBody Department department) {
        if (department.getId() == null) {
            throw new BusinessException("科室ID不能为空");
        }
        if (department.getName() == null || department.getName().trim().isEmpty()) {
            throw new BusinessException("科室名称不能为空");
        }
        departmentService.updateDepartment(department);
    }

    @DeleteMapping("/{id}")
    public void deleteDepartment(@PathVariable Integer id) {
        Department department = departmentService.findById(id);
        if (department == null) {
            throw new BusinessException(404, "科室不存在");
        }
        departmentService.deleteDepartment(id);
    }

    @GetMapping("/{id}/doctors")
    public List<String> getDoctorsByDepartment(@PathVariable Integer id) {
        List<String> doctors = departmentService.findDoctorsByDepartmentId(id);
        if (doctors == null || doctors.isEmpty()) {
            throw new BusinessException(404, "该科室下无医生");
        }
        return doctors;
    }

    @GetMapping("/{id}/clinic-rooms")
    public List<String> getClinicRoomsByDepartment(@PathVariable Integer id) {
        List<String> rooms = departmentService.findClinicRoomsByDepartmentId(id);
        if (rooms == null || rooms.isEmpty()) {
            throw new BusinessException(404, "该科室下无诊室");
        }
        return rooms;
    }
}