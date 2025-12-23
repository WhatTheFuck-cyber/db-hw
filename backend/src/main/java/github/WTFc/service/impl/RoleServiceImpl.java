
package github.WTFc.service.impl;

import github.WTFc.entity.Role;
import github.WTFc.mapper.RoleMapper;
import github.WTFc.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import github.WTFc.entity.RolePermission;
import github.WTFc.mapper.RolePermissionMapper;


/**
 * 角色服务实现类
 */
@Service
public class RoleServiceImpl implements RoleService {

    @Autowired
    private RoleMapper roleMapper;
    
    @Autowired
    private RolePermissionMapper rolePermissionMapper;

    @Override
    public List<Role> findAll() {
        return roleMapper.findAll();
    }

    @Override
    public Role findById(Integer id) {
        return roleMapper.findAll().stream()
                .filter(role -> role.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void addRole(Role role) {
        roleMapper.insert(role);
    }

    @Override
    public void updateRole(Role role) {
        roleMapper.update(role);
    }

    @Override
    public void deleteRole(Integer id) {
        roleMapper.delete(id);
    }


    @Override
    public boolean assignPermissions(Integer roleId, List<Integer> permissionIds) {
        // 先删除原有权限
        rolePermissionMapper.deleteByRoleId(roleId);
        // 批量插入新权限
        if (permissionIds != null && !permissionIds.isEmpty()) {
            List<RolePermission> list = permissionIds.stream()
                    .map(pid -> {
                        RolePermission rp = new RolePermission();
                        rp.setRoleId(roleId);
                        rp.setPermissionId(pid);
                        return rp;
                    }).toList();
            rolePermissionMapper.insertBatch(list);
        }
        return true;
    }

    @Override
    public List<Integer> getPermissionIdsByRoleId(Integer roleId) {
        return rolePermissionMapper.findPermissionIdsByRoleId(roleId);
    }
}