package github.WTFc.mapper;

import github.WTFc.entity.Permission;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 权限Mapper接口
 */
@Mapper
public interface PermissionMapper {

    @Select("SELECT * FROM permission ORDER BY sort, id")
    List<Permission> findAll();

    @Select("SELECT * FROM permission WHERE id = #{id}")
    Permission findById(Integer id);

    @Select("SELECT * FROM permission WHERE perm_code = #{permCode}")
    Permission findByPermCode(String permCode);

    @Insert("INSERT INTO permission(perm_code, perm_name, perm_type, parent_id, sort) " +
            "VALUES(#{permCode}, #{permName}, #{permType}, #{parentId}, #{sort})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Permission permission);

    @Update("UPDATE permission SET " +
            "perm_code = #{permCode}, " +
            "perm_name = #{permName}, " +
            "perm_type = #{permType}, " +
            "parent_id = #{parentId}, " +
            "sort = #{sort} " +
            "WHERE id = #{id}")
    void update(Permission permission);

    @Delete("DELETE FROM permission WHERE id = #{id}")
    void delete(Integer id);
}
