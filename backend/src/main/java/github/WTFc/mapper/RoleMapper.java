package github.WTFc.mapper;

import github.WTFc.entity.Role;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 角色Mapper接口
 */
@Mapper
public interface RoleMapper {

    @Select("SELECT * FROM role ORDER BY id")
    List<Role> findAll();

    @Select("SELECT * FROM role WHERE id = #{id}")
    Role findById(Integer id);

    @Select("SELECT * FROM role WHERE role_code = #{roleCode}")
    Role findByRoleCode(String roleCode);

    @Insert("INSERT INTO role(role_code, role_name, description, create_time, update_time) " +
            "VALUES(#{roleCode}, #{roleName}, #{description}, #{createTime}, #{updateTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Role role);

    @Update("UPDATE role SET " +
            "role_code = #{roleCode}, " +
            "role_name = #{roleName}, " +
            "description = #{description} " +
            "WHERE id = #{id}")
    void update(Role role);

    @Delete("DELETE FROM role WHERE id = #{id}")
    void delete(Integer id);
}
