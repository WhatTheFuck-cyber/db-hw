package github.WTFc.service;

import github.WTFc.entity.Permission;
import java.util.List;

/**
 * 权限服务接口
 */
public interface PermissionService {

    /**
     * 查询所有权限
     * @return 权限列表
     */
    List<Permission> findAll();

    /**
     * 根据ID查询权限
     * @param id 权限ID
     * @return 权限信息
     */
    Permission findById(Integer id);

    /**
     * 添加权限
     * @param permission 权限信息
     */
    void addPermission(Permission permission);

    /**
     * 更新权限信息
     * @param permission 权限信息
     */
    void updatePermission(Permission permission);

    /**
     * 删除权限
     * @param id 权限ID
     */
    void deletePermission(Integer id);
}