package github.WTFc.mapper;

import github.WTFc.entity.Department;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 科室Mapper接口
 */
@Mapper
public interface DepartmentMapper {

    @Select("SELECT * FROM department")
    List<Department> findAll();

    @Select("SELECT * FROM department WHERE id = #{id}")
    Department findById(Integer id);

    @Insert("INSERT INTO department(name, description) VALUES(#{name}, #{description})")
    void insert(Department department); // 修复参数名（原clinicRoom错误）

    @Update("UPDATE department SET name = #{name}, description = #{description} WHERE id = #{id}")
    void update(Department department); // 修复参数名（原clinicRoom错误）

    @Delete("DELETE FROM department WHERE id = #{id}")
    void delete(Integer id);

    // 查询科室下所有医生（假设关联表为doctor，关联字段department_id）
    @Select("SELECT name FROM doctor WHERE department_id = #{departmentId}")
    List<String> findDoctorsByDepartmentId(Integer departmentId);

    // 查询科室下所有诊室（假设关联表为clinic_room，关联字段department_id）
    @Select("SELECT room_number FROM clinic_room WHERE department_id = #{departmentId}")
    List<String> findClinicRoomsByDepartmentId(Integer departmentId);
}