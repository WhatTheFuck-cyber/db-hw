package github.WTFc.entity;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * 员工实体类
 * 映射数据库 employee 表
 */
@Data
public class Employee {
    private Integer id;           // 员工ID（主键）
    private String jobNo;         // 工号（必填，唯一）
    private String name;          // 员工姓名（必填）
    private String position;      // 岗位（医生/护士/行政/收费/前台）
    private Integer departmentId; // 所属部门或科室ID（可选）
    private String title;         // 职称（如主任医师、护士）
    private String phone;         // 联系电话（可选）
    private String workStatus;    // 工作状态（空闲/在忙）
    private Integer schedulingPermission; // 排班权限（1=有，0=无）
}
