package github.WTFc.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 排班实体类
 */
@Data
public class Scheduling {
    private Integer id; // 排班ID
    private Integer doctorId; // 医生ID
    private Integer clinicRoomId; // 诊室ID
    private LocalDateTime startTime; // 接诊开始时间
    private LocalDateTime endTime; // 接诊结束时间
    private String status; // 排班状态
}