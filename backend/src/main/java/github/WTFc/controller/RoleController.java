
package github.WTFc.controller;

import github.WTFc.entity.Role;
import github.WTFc.exception.BusinessException;
import github.WTFc.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 角色控制器
 */
@RestController
@RequestMapping("/api/roles")
public class RoleController {

    @Autowired
    private RoleService roleService;

    @GetMapping
    public List<Role> getAllRoles() {
        return roleService.findAll();
    }

    @GetMapping("/{id}")
    public Role getRoleById(@PathVariable Integer id) {
        if (id == null || id <= 0) {
            throw new BusinessException(400, "无效的角色ID");
        }
        Role role = roleService.findById(id);
        if (role == null) {
            throw new BusinessException(404, "未找到该角色");
        }
        return role;
    }

    @PostMapping
    public void addRole(@RequestBody Role role) {
        if (role == null) {
            throw new BusinessException(400, "角色信息不能为空");
        }
        roleService.addRole(role);
    }

    @PutMapping
    public void updateRole(@RequestBody Role role) {
        if (role == null || role.getId() == null) {
            throw new BusinessException(400, "角色信息或ID不能为空");
        }
        if (roleService.findById(role.getId()) == null) {
            throw new BusinessException(404, "未找到该角色");
        }
        roleService.updateRole(role);
    }

    @DeleteMapping("/{id}")
    public void deleteRole(@PathVariable Integer id) {
        if (id == null || id <= 0) {
            throw new BusinessException(400, "无效的角色ID");
        }
        if (roleService.findById(id) == null) {
            throw new BusinessException(404, "未找到该角色");
        }
        roleService.deleteRole(id);
    }

    // 分配权限给角色
    @PostMapping("/{id}/permissions")
    public boolean assignPermissions(@PathVariable Integer id, @RequestBody List<Integer> permissionIds) {
        if (id == null || id <= 0) {
            throw new BusinessException(400, "无效的角色ID");
        }
        if (roleService.findById(id) == null) {
            throw new BusinessException(404, "未找到该角色");
        }
        return roleService.assignPermissions(id, permissionIds);
    }

    // 查询角色已分配的权限ID
    @GetMapping("/{id}/permissions")
    public List<Integer> getPermissionIdsByRoleId(@PathVariable Integer id) {
        if (id == null || id <= 0) {
            throw new BusinessException(400, "无效的角色ID");
        }
        if (roleService.findById(id) == null) {
            throw new BusinessException(404, "未找到该角色");
        }
        return roleService.getPermissionIdsByRoleId(id);
    }
}