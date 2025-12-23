package github.WTFc.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 角色-权限关联实体类
 */
@Data
public class RolePermission {
    private Integer id; // 关联ID
    private Integer roleId; // 角色ID
    private Integer permissionId; // 权限ID
    private LocalDateTime createTime; // 关联时间
}