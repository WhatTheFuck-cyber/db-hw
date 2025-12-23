package github.WTFc.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 员工-角色关联实体类（映射中间表employee_role）
 * 适配Employee模块的Jakarta规范，补充数据校验
 */
@Data
@Entity
@Table(name = "employee_role", indexes = {
        // 联合唯一索引：避免同一员工重复绑定同一角色
        @Index(name = "idx_emp_role", unique = true, columnList = "employee_id, role_id")
})
public class EmployeeRole {
    /** 关联记录ID（主键，自增） */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /** 员工ID（关联员工表，必填） */
    @NotNull(message = "员工ID不能为空")
    @Column(name = "employee_id", nullable = false)
    private Integer employeeId;

    /** 角色ID（关联角色表，必填） */
    @NotNull(message = "角色ID不能为空")
    @Column(name = "role_id", nullable = false)
    private Integer roleId;

    /** 关联关系创建时间（默认当前时间） */
    @Column(name = "create_time", nullable = false, updatable = false)
    private LocalDateTime createTime = LocalDateTime.now();
}