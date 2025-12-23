package github.WTFc.controller;

import github.WTFc.exception.BusinessException;
import github.WTFc.entity.Payment;
import github.WTFc.entity.Treatment;
import github.WTFc.service.PaymentService;
import github.WTFc.service.TreatmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 缴费管理控制器
 * 提供患者就诊缴费结算、缴费记录查询等接口，包含完整的缴费金额校验、就诊记录状态校验逻辑
 *
 * @author （可补充作者信息）
 * @date （可补充日期信息）
 */
@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @Autowired
    private TreatmentService treatmentService;

    /**
     * 患者就诊缴费结算
     * 完成缴费记录创建，并将对应就诊记录状态更新为"已出院"，包含金额合法性、就诊记录有效性校验
     *
     * @param treatmentId           就诊记录ID（必填），关联待缴费的就诊记录
     * @param amount                总缴费金额（必填），需大于0
     * @param medicalInsuranceAmount 医保报销金额（必填），不能大于总缴费金额
     * @param paymentMethod         支付方式（必填），如"微信支付/支付宝/现金"等
     * @return 生成的缴费记录（Payment），包含自付金额、缴费时间等完整信息
     * @throws BusinessException 1. 必要参数为空（就诊ID/总金额/支付方式）；
     *                          2. 总缴费金额≤0；
     *                          3. 医保报销金额＞总缴费金额；
     *                          4. 404 - 就诊记录不存在；
     *                          5. 该就诊记录已完成缴费，无法重复结算
     */
    @PostMapping("/settle")
    public Payment settlePayment(@RequestParam Integer treatmentId,
                                 @RequestParam BigDecimal amount,
                                 @RequestParam BigDecimal medicalInsuranceAmount,
                                 @RequestParam String paymentMethod) {
        // 校验必要参数非空
        if (treatmentId == null || amount == null || paymentMethod == null || paymentMethod.trim().isEmpty()) {
            throw new BusinessException("必要参数不能为空");
        }

        // 校验总金额大于0
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("缴费金额必须大于0");
        }

        // 计算自付金额并校验（医保金额不能超过总金额）
        BigDecimal selfPayAmount = amount.subtract(medicalInsuranceAmount);
        if (selfPayAmount.compareTo(BigDecimal.ZERO) < 0) {
            throw new BusinessException("医保报销金额不能大于总缴费金额");
        }

        // 校验就诊记录是否存在
        Treatment treatment = treatmentService.findById(treatmentId);
        if (treatment == null) {
            throw new BusinessException(404, "就诊记录不存在");
        }

        // 校验就诊状态是否为"待缴费"（避免重复缴费）
        if (!"待缴费".equals(treatment.getStatus())) {
            throw new BusinessException("该就诊记录已完成缴费");
        }

        // 构建缴费记录
        Payment payment = new Payment();
        payment.setTreatmentId(treatmentId);
        payment.setAmount(amount);
        payment.setMedicalInsuranceAmount(medicalInsuranceAmount);
        payment.setSelfPayAmount(selfPayAmount);
        payment.setPaymentTime(LocalDateTime.now());
        payment.setPaymentMethod(paymentMethod);

        // 保存缴费记录
        paymentService.addPayment(payment);

        // 更新就诊状态为"已出院"
        treatment.setStatus("已出院");
        treatmentService.updateTreatment(treatment);

        return payment;
    }

    /**
     * 查询所有缴费记录
     * 返回系统中所有的患者缴费记录，无数据时返回空列表
     *
     * @return 缴费记录列表（List<Payment>）
     */
    @GetMapping
    public List<Payment> getAllPayments() {
        return paymentService.findAll();
    }

    /**
     * 根据ID查询单个缴费记录
     *
     * @param id 缴费记录ID（路径参数，非空）
     * @return 匹配的缴费记录（Payment）
     * @throws BusinessException 404 - 缴费记录ID不存在
     */
    @GetMapping("/{id}")
    public Payment getPaymentById(@PathVariable Integer id) {
        Payment payment = paymentService.findById(id);
        if (payment == null) {
            throw new BusinessException(404, "缴费记录不存在");
        }
        return payment;
    }
}