package github.WTFc.entity;

import lombok.Data;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * 缴费实体类
 */
@Data
public class Payment {
    private Integer id; // 缴费ID
    private Integer treatmentId; // 关联就诊ID
    private BigDecimal amount; // 总金额
    private BigDecimal medicalInsuranceAmount; // 医保报销金额
    private BigDecimal selfPayAmount; // 自费金额
    private LocalDateTime paymentTime; // 缴费时间
    private String paymentMethod; // 支付方式
}