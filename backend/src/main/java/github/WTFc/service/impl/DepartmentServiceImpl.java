package github.WTFc.service.impl;

import github.WTFc.entity.Department;
import github.WTFc.exception.BusinessException;
import github.WTFc.mapper.DepartmentMapper;
import github.WTFc.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;

/**
 * 科室服务实现类
 */
@Service
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentMapper departmentMapper;

    @Override
    public List<Department> findAll() {
        return departmentMapper.findAll();
    }

    @Override
    public Department findById(Integer id) {
        if (id == null) {
            throw new BusinessException("科室ID不能为空");
        }
        return departmentMapper.findById(id); // 直接调用mapper查询（性能优化）
    }

    @Override
    public void addDepartment(Department department) {
        // 校验名称唯一性
        List<Department> allDepartments = departmentMapper.findAll();
        boolean nameExists = allDepartments.stream()
                .anyMatch(dept -> dept.getName().equals(department.getName().trim()));
        if (nameExists) {
            throw new BusinessException("科室名称已存在");
        }
        departmentMapper.insert(department);
    }

    @Override
    public void updateDepartment(Department department) {
        // 校验科室是否存在
        Department existDept = departmentMapper.findById(department.getId());
        if (existDept == null) {
            throw new BusinessException("科室不存在，无法更新");
        }
        // 校验名称唯一性（排除自身）
        List<Department> allDepartments = departmentMapper.findAll();
        boolean nameExists = allDepartments.stream()
                .anyMatch(dept -> !dept.getId().equals(department.getId())
                        && dept.getName().equals(department.getName().trim()));
        if (nameExists) {
            throw new BusinessException("科室名称已存在");
        }
        departmentMapper.update(department);
    }

    @Override
    public void deleteDepartment(Integer id) {
        // 校验是否有关联医生
        List<String> doctors = departmentMapper.findDoctorsByDepartmentId(id);
        if (!CollectionUtils.isEmpty(doctors)) {
            throw new BusinessException("该科室下存在医生，无法删除");
        }
        // 校验是否有关联诊室
        List<String> rooms = departmentMapper.findClinicRoomsByDepartmentId(id);
        if (!CollectionUtils.isEmpty(rooms)) {
            throw new BusinessException("该科室下存在诊室，无法删除");
        }
        departmentMapper.delete(id);
    }

    @Override
    public List<String> findDoctorsByDepartmentId(Integer departmentId) {
        return departmentMapper.findDoctorsByDepartmentId(departmentId);
    }

    @Override
    public List<String> findClinicRoomsByDepartmentId(Integer departmentId) {
        return departmentMapper.findClinicRoomsByDepartmentId(departmentId);
    }
}