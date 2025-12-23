package github.WTFc.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 处方实体类
 */
@Data
public class Prescription {
    private Integer id; // 处方ID
    private Integer treatmentId; // 关联就诊ID
    private String drugName; // 药品名称
    private String dosage; // 剂量
    private String frequency; // 使用/服用频率
    private LocalDateTime createTime; // 创建时间
    private String status; // 处方状态
}