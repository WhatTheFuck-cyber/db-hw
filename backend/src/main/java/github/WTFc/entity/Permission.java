package github.WTFc.entity;

import lombok.Data;

/**
 * 权限实体类
 */
@Data
public class Permission {
    private Integer id; // 权限ID
    private String permCode; // 权限编码
    private String permName; // 权限名称
    private String permType; // 权限类型
    private Integer parentId; // 父权限ID
    private Integer sort; // 排序值
}