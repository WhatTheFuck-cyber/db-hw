package github.WTFc.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 角色实体类
 */
@Data
public class Role {
    private Integer id; // 角色ID
    private String roleCode; // 角色编码
    private String roleName; // 角色名称
    private String description; // 角色描述
    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 更新时间
}