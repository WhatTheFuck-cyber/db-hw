package github.WTFc.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 检查单实体类
 */
@Data
public class Examination {
    private Integer id; // 检查单ID
    private Integer treatmentId; // 关联就诊ID
    private String itemName; // 检查项目名称
    private String description; // 检查说明
    private LocalDateTime createTime; // 创建时间
    private String status; // 检查状态
}