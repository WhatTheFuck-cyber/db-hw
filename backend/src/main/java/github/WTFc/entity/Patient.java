package github.WTFc.entity;

import lombok.Data;
import java.time.LocalDateTime;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

/**
 * 患者实体类
 * 存储患者基本信息，与就诊记录(Treatment)为一对多关系
 */
@Data
public class Patient {
    private Integer id; // 患者ID（自增主键）

    @NotBlank(message = "患者姓名不能为空")
    private String name; // 患者姓名

    @NotBlank(message = "性别不能为空")
    @Pattern(regexp = "^(男|女)$", message = "性别只能是'男'或'女'")
    private String gender; // 性别

    @NotBlank(message = "身份证号不能为空")
    @Pattern(regexp = "^[1-9]\\d{5}(18|19|20)\\d{2}((0[1-9])|(1[0-2]))(([0-2][1-9])|10|20|30|31)\\d{3}[0-9Xx]$",
            message = "身份证号格式不正确")
    private String idCard; // 身份证号（唯一）

    @NotBlank(message = "联系电话不能为空")
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
    private String phone; // 联系电话

    private LocalDateTime registerTime; // 注册时间（默认系统时间）
}