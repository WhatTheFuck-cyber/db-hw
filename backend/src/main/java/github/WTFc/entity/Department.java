package github.WTFc.entity;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Null;

/**
 * 科室实体类
 */
@Data
public class Department {
    @Null(message = "新增时ID必须为空", groups = {AddGroup.class})
    private Integer id; // 科室ID

    @NotBlank(message = "科室名称不能为空")
    private String name; // 科室名称

    private String description; // 科室描述

    // 分组校验接口（用于区分新增/更新场景）
    public interface AddGroup {}
    public interface UpdateGroup {}
}