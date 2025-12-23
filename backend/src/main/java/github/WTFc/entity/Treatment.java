package github.WTFc.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 就诊实体类
 */
@Data
public class Treatment {
    private Integer id; // 就诊ID
    private Integer patientId; // 患者ID
    private Integer appointmentId; // 关联预约ID
    private Integer doctorId; // 接诊医生ID
    private Integer clinicRoomId; // 就诊诊室ID
    private LocalDateTime treatmentTime; // 就诊时间
    private String diagnosis; // 诊断结果
    private String status; // 就诊状态
}