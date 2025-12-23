
package github.WTFc.service;

import github.WTFc.entity.Role;
import java.util.List;

/**
 * 角色服务接口
 */
public interface RoleService {

    /**
     * 查询所有角色
     * @return 角色列表
     */
    List<Role> findAll();

    /**
     * 根据ID查询角色
     * @param id 角色ID
     * @return 角色信息
     */
    Role findById(Integer id);

    /**
     * 添加角色
     * @param role 角色信息
     */
    void addRole(Role role);

    /**
     * 更新角色信息
     * @param role 角色信息
     */
    void updateRole(Role role);

    /**
     * 删除角色
     * @param id 角色ID
     */
    void deleteRole(Integer id);

        /**
     * 分配权限给角色
     */
    boolean assignPermissions(Integer roleId, List<Integer> permissionIds);

    /**
     * 查询角色已分配的权限ID
     */
    List<Integer> getPermissionIdsByRoleId(Integer roleId);
}