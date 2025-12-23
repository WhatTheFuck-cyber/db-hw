package github.WTFc.controller;

import github.WTFc.entity.Permission;
import github.WTFc.exception.BusinessException;
import github.WTFc.service.PermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 权限控制器
 */
@RestController
@RequestMapping("/api/permissions")
public class PermissionController {

    @Autowired
    private PermissionService permissionService;

    @GetMapping
    public List<Permission> getAllPermissions() {
        return permissionService.findAll();
    }

    @GetMapping("/{id}")
    public Permission getPermissionById(@PathVariable Integer id) {
        if (id == null || id <= 0) {
            throw new BusinessException(400, "无效的权限ID");
        }
        Permission permission = permissionService.findById(id);
        if (permission == null) {
            throw new BusinessException(404, "未找到该权限");
        }
        return permission;
    }

    @PostMapping
    public void addPermission(@RequestBody Permission permission) {
        if (permission == null) {
            throw new BusinessException(400, "权限信息不能为空");
        }
        permissionService.addPermission(permission);
    }

    @PutMapping
    public void updatePermission(@RequestBody Permission permission) {
        if (permission == null || permission.getId() == null) {
            throw new BusinessException(400, "权限信息或ID不能为空");
        }
        if (permissionService.findById(permission.getId()) == null) {
            throw new BusinessException(404, "未找到该权限");
        }
        permissionService.updatePermission(permission);
    }

    @DeleteMapping("/{id}")
    public void deletePermission(@PathVariable Integer id) {
        if (id == null || id <= 0) {
            throw new BusinessException(400, "无效的权限ID");
        }
        if (permissionService.findById(id) == null) {
            throw new BusinessException(404, "未找到该权限");
        }
        permissionService.deletePermission(id);
    }
}