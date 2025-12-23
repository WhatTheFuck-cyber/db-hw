package github.WTFc.entity;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 诊室实体类
 */
@Data
public class ClinicRoom {
    private Integer id; // 诊室ID（自增）

    @NotBlank(message = "诊室编号不能为空")
    private String roomNo; // 诊室编号

    @NotNull(message = "所属科室ID不能为空")
    private Integer departmentId; // 所属科室ID

    // 状态限制：正常/停用
    private String status; // 诊室状态（正常：NORMAL，停用：DISABLED）
}