package github.WTFc.service.impl;

import github.WTFc.entity.Permission;
import github.WTFc.mapper.PermissionMapper;
import github.WTFc.service.PermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 权限服务实现类
 */
@Service
public class PermissionServiceImpl implements PermissionService {

    @Autowired
    private PermissionMapper permissionMapper;

    @Override
    public List<Permission> findAll() {
        return permissionMapper.findAll();
    }

    @Override
    public Permission findById(Integer id) {
        return permissionMapper.findAll().stream()
                .filter(permission -> permission.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void addPermission(Permission permission) {
        permissionMapper.insert(permission);
    }

    @Override
    public void updatePermission(Permission permission) {
        permissionMapper.update(permission);
    }

    @Override
    public void deletePermission(Integer id) {
        permissionMapper.delete(id);
    }
}