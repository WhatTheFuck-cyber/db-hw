package github.WTFc.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 预约实体类
 */
@Data
public class Appointment {
    private Integer id; // 预约ID（主键）
    private Integer patientId; // 患者ID（非空）
    private Integer departmentId; // 就诊科室ID（非空）
    private LocalDateTime expectedArrivalTime; // 预计到达时间
    private String status; // 预约状态（待就诊/就诊中/已取消/已完成）
    private LocalDateTime createTime; // 预约创建时间
    private String voucherNo; // 预约凭证号（唯一）

    // 状态常量（避免硬编码）
    public static final String STATUS_PENDING = "待就诊";
    public static final String STATUS_IN_PROGRESS = "就诊中";
    public static final String STATUS_CANCELLED = "已取消";
    public static final String STATUS_COMPLETED = "已完成";
}