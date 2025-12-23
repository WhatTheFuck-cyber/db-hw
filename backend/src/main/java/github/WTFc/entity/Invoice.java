package github.WTFc.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 发票实体类
 */
@Data
public class Invoice {
    private Integer id; // 发票ID
    private Integer paymentId; // 关联缴费ID
    private String invoiceNo; // 发票编号
    private LocalDateTime issueTime; // 开票时间
    private String type; // 发票类型
    private String status; // 发票状态
}