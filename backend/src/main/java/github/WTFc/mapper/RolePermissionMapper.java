package github.WTFc.mapper;

import github.WTFc.entity.RolePermission;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 角色-权限关联Mapper接口
 */
@Mapper
public interface RolePermissionMapper {

    @Select("SELECT * FROM role_permission ORDER BY create_time DESC")
    List<RolePermission> findAll();

    @Select("SELECT * FROM role_permission WHERE id = #{id}")
    RolePermissionMapper findById(Integer id);

    @Insert("INSERT INTO role_permission(role_id, permission_id, create_time) " +
            "VALUES(#{roleId}, #{permissionId}, #{createTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(RolePermission rolePermission);

    @Delete("DELETE FROM role_permission WHERE id = #{id}")
    void delete(Integer id);

    @Delete("DELETE FROM role_permission WHERE role_id = #{roleId}")
    void deleteByRoleId(Integer roleId);

    @Delete("DELETE FROM role_permission WHERE permission_id = #{permissionId}")
    void deleteByPermissionId(Integer permissionId);

    @Select("SELECT permission_id FROM role_permission WHERE role_id = #{roleId}")
    List<Integer> findPermissionIdsByRoleId(Integer roleId);

    @Insert("<script>" +
            "INSERT INTO role_permission(role_id, permission_id, create_time) VALUES " +
            "<foreach collection='list' item='item' separator=','>" +
            "(#{item.roleId}, #{item.permissionId}, #{item.createTime})" +
            "</foreach>" +
            "</script>")
    void insertBatch(List<RolePermission> list);
}
