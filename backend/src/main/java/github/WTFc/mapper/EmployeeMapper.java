package github.WTFc.mapper;

import github.WTFc.entity.Employee;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 员工Mapper接口（MyBatis）
 */
@Mapper
public interface EmployeeMapper {

    /**
     * 查询所有员工
     */
    @Select("SELECT id, job_no, name, position, department_id, title, phone, work_status, scheduling_permission " +
            "FROM employee ORDER BY id")
    List<Employee> findAll();

    /**
     * 根据ID查询员工
     */
    @Select("SELECT id, job_no, name, position, department_id, title, phone, work_status, scheduling_permission " +
            "FROM employee WHERE id = #{id}")
    Employee findById(Integer id);

    /**
     * 根据工号查询
     */
    @Select("SELECT id, job_no, name, position, department_id, title, phone, work_status, scheduling_permission " +
            "FROM employee WHERE job_no = #{jobNo}")
    Employee findByJobNo(String jobNo);

    /**
     * 根据科室ID查询员工
     */
    @Select("SELECT id, job_no, name, position, department_id, title, phone, work_status, scheduling_permission " +
            "FROM employee WHERE department_id = #{departmentId}")
    List<Employee> findByDepartmentId(Integer departmentId);

    /**
     * 查询指定科室的可用医生
     */
    @Select("SELECT id, job_no, name, position, department_id, title, phone, work_status, scheduling_permission " +
            "FROM employee WHERE position = '医生' AND department_id = #{departmentId} AND work_status = '空闲'")
    List<Employee> findAvailableDoctors(Integer departmentId);

    /**
     * 新增员工
     */
    @Insert("INSERT INTO employee(job_no, name, position, department_id, title, phone, work_status, scheduling_permission) " +
            "VALUES(#{jobNo}, #{name}, #{position}, #{departmentId}, #{title}, #{phone}, #{workStatus}, #{schedulingPermission})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Employee employee);

    /**
     * 更新员工
     */
    @Update("UPDATE employee SET " +
            "job_no = #{jobNo}, name = #{name}, position = #{position}, department_id = #{departmentId}, " +
            "title = #{title}, phone = #{phone}, work_status = #{workStatus}, scheduling_permission = #{schedulingPermission} " +
            "WHERE id = #{id}")
    void update(Employee employee);

    /**
     * 删除员工
     */
    @Delete("DELETE FROM employee WHERE id = #{id}")
    void delete(Integer id);
}
