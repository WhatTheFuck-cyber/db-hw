package github.WTFc.mapper;

import github.WTFc.entity.EmployeeRole;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 员工-角色关联Mapper接口（适配Employee模块规范，修复原有错误）
 */
@Mapper
public interface EmployeeRoleMapper {

    /**
     * 查询所有员工-角色关联记录（基础方法）
     */
    @Select("SELECT * FROM employee_role ORDER BY create_time DESC")
    List<EmployeeRole> findAll();

    /**
     * 根据员工ID查询关联的所有角色ID（核心业务方法：获取员工的角色列表）
     */
    @Select("SELECT role_id FROM employee_role WHERE employee_id = #{employeeId}")
    List<Integer> findRoleIdsByEmployeeId(Integer employeeId);

    /**
     * 根据角色ID查询关联的所有员工ID（核心业务方法：获取角色下的员工列表）
     */
    @Select("SELECT employee_id FROM employee_role WHERE role_id = #{roleId}")
    List<Integer> findEmployeeIdsByRoleId(Integer roleId);

    /**
     * 新增员工-角色关联（修复原参数类型错误：从Treatment改为EmployeeRole）
     */
    @Insert("INSERT INTO employee_role(employee_id, role_id, create_time) " +
            "VALUES(#{employeeId}, #{roleId}, #{createTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(EmployeeRole employeeRole);

    /**
     * 删除指定的员工-角色关联（修复原参数类型错误）
     */
    @Delete("DELETE FROM employee_role WHERE id = #{id}")
    void delete(Integer id);

    /**
     * 批量删除员工的所有角色关联（核心业务方法：员工离职/调岗时清空角色）
     */
    @Delete("DELETE FROM employee_role WHERE employee_id = #{employeeId}")
    void deleteByEmployeeId(Integer employeeId);

    /**
     * 删除指定员工的指定角色关联（核心业务方法：移除员工的某个角色）
     */
    @Delete("DELETE FROM employee_role WHERE employee_id = #{employeeId} AND role_id = #{roleId}")
    void deleteByEmpIdAndRoleId(@Param("employeeId") Integer employeeId, @Param("roleId") Integer roleId);
}