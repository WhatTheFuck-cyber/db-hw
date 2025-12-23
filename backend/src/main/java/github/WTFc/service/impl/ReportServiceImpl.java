package github.WTFc.service.impl;

import github.WTFc.entity.Payment;
import github.WTFc.entity.Treatment;
import github.WTFc.service.EmployeeService;
import github.WTFc.service.PaymentService;
import github.WTFc.service.ReportService;
import github.WTFc.service.TreatmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.math.BigDecimal;

/**
 * 报表业务层实现类
 * 处理收费报表生成、医院营收统计、科室/医生营收统计、就诊次数统计等报表相关业务逻辑
 */
@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private PaymentService paymentService;

    @Autowired
    private TreatmentService treatmentService;

    @Autowired
    private EmployeeService employeeService;

    /**
     * 生成收费报表（支持按时间、科室、医生筛选）
     * @param startDate 统计开始日期
     * @param endDate 统计结束日期
     * @param departmentId 科室ID（可为null，null表示不按科室筛选）
     * @param doctorId 医生ID（可为null，null表示不按医生筛选）
     * @return 包含统计维度和结果的Map，字段说明：
     *         startDate/endDate：统计时间范围
     *         departmentId/doctorId：筛选的科室/医生ID
     *         totalRevenue：总营收
     *         totalInsurance：医保支付总额
     *         totalSelfPay：自费支付总额
     *         visitCount：就诊人次
     *         paymentDetails：符合条件的支付明细列表
     */

    /**
     * 统计指定时间范围内的医院整体营收
     * @param startDate 统计开始日期
     * @param endDate 统计结束日期
     * @return 营收统计结果Map，字段：totalRevenue(总营收)、totalInsurance(医保总额)、totalSelfPay(自费总额)
     */
    @Override
    public Map<String, BigDecimal> calculateHospitalRevenue(LocalDate startDate, LocalDate endDate) {
        List<Payment> allPayments = paymentService.findAll();
        LocalDateTime startDateTime = startDate.atStartOfDay();
        LocalDateTime endDateTime = endDate.atTime(23, 59, 59);

        // 筛选指定时间范围内的支付记录
        List<Payment> filteredPayments = allPayments.stream()
                .filter(payment -> {
                    LocalDateTime paymentTime = payment.getPaymentTime();
                    return paymentTime.isAfter(startDateTime) && paymentTime.isBefore(endDateTime);
                })
                .collect(Collectors.toList());

        // 计算总营收
        BigDecimal totalRevenue = filteredPayments.stream()
                .map(Payment::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // 计算医保支付总额
        BigDecimal totalInsurance = filteredPayments.stream()
                .map(Payment::getMedicalInsuranceAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // 计算自费支付总额
        BigDecimal totalSelfPay = filteredPayments.stream()
                .map(Payment::getSelfPayAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return Map.of(
                "totalRevenue", totalRevenue,
                "totalInsurance", totalInsurance,
                "totalSelfPay", totalSelfPay
        );
    }

    /**
     * 按科室统计指定时间范围内的营收
     * @param startDate 统计开始日期
     * @param endDate 统计结束日期
     * @return 科室营收Map，key为"科室 + 科室ID"，value为对应科室营收总额
     */
    @Override
    public Map<String, BigDecimal> calculateRevenueByDepartment(LocalDate startDate, LocalDate endDate) {
        List<Payment> allPayments = paymentService.findAll();
        List<Treatment> allTreatments = treatmentService.findAll();
        LocalDateTime startDateTime = startDate.atStartOfDay();
        LocalDateTime endDateTime = endDate.atTime(23, 59, 59);

        // 筛选指定时间范围内的支付记录
        List<Payment> filteredPayments = allPayments.stream()
                .filter(payment -> {
                    LocalDateTime paymentTime = payment.getPaymentTime();
                    return paymentTime.isAfter(startDateTime) && paymentTime.isBefore(endDateTime);
                })
                .collect(Collectors.toList());

        // 按科室ID分组统计支付记录
        Map<Integer, List<Payment>> paymentsByDepartment = filteredPayments.stream()
                .collect(Collectors.groupingBy(payment -> {
                    // 获取对应的就诊记录以提取医生ID
                    Treatment treatment = allTreatments.stream()
                            .filter(t -> t.getId().equals(payment.getTreatmentId()))
                            .findFirst().orElse(null);

                    if (treatment == null) {
                        return -1; // 无效的就诊记录（无对应就诊信息）
                    }

                    // 通过医生ID获取医生信息，再提取科室ID
                    var doctor = employeeService.findById(treatment.getDoctorId());
                    return doctor != null ? doctor.getDepartmentId() : -1;
                }));

        // 计算每个科室的营收总额
        return paymentsByDepartment.entrySet().stream()
                .filter(entry -> entry.getKey() != -1) // 过滤无效的科室ID
                .collect(Collectors.toMap(
                        entry -> "科室 " + entry.getKey(), // 此处可进一步获取科室名称，暂时使用科室ID
                        entry -> entry.getValue().stream()
                                .map(Payment::getAmount)
                                .reduce(BigDecimal.ZERO, BigDecimal::add)
                ));
    }

    /**
     * 按医生统计指定时间范围内的营收
     * @param startDate 统计开始日期
     * @param endDate 统计结束日期
     * @return 医生营收Map，key为医生姓名（或"未知医生(医生ID)"），value为对应医生营收总额
     */
    @Override
    public Map<String, BigDecimal> calculateRevenueByDoctor(LocalDate startDate, LocalDate endDate) {
        List<Payment> allPayments = paymentService.findAll();
        List<Treatment> allTreatments = treatmentService.findAll();
        LocalDateTime startDateTime = startDate.atStartOfDay();
        LocalDateTime endDateTime = endDate.atTime(23, 59, 59);

        // 筛选指定时间范围内的支付记录
        List<Payment> filteredPayments = allPayments.stream()
                .filter(payment -> {
                    LocalDateTime paymentTime = payment.getPaymentTime();
                    return paymentTime.isAfter(startDateTime) && paymentTime.isBefore(endDateTime);
                })
                .collect(Collectors.toList());

        // 按医生ID分组统计支付记录
        Map<Integer, List<Payment>> paymentsByDoctor = filteredPayments.stream()
                .collect(Collectors.groupingBy(payment -> {
                    // 获取对应的就诊记录以提取医生ID
                    Treatment treatment = allTreatments.stream()
                            .filter(t -> t.getId().equals(payment.getTreatmentId()))
                            .findFirst().orElse(null);
                    return treatment != null ? treatment.getDoctorId() : -1;
                }));

        // 计算每个医生的营收总额
        return paymentsByDoctor.entrySet().stream()
                .filter(entry -> entry.getKey() != -1) // 过滤无效的医生ID
                .collect(Collectors.toMap(
                        entry -> {
                            // 获取医生姓名
                            var doctor = employeeService.findById(entry.getKey());
                            return doctor != null ? doctor.getName() : "未知医生(" + entry.getKey() + ")";
                        },
                        entry -> entry.getValue().stream()
                                .map(Payment::getAmount)
                                .reduce(BigDecimal.ZERO, BigDecimal::add)
                ));
    }

    /**
     * 统计指定时间范围内的就诊次数（支持按科室、医生筛选）
     * @param startDate 统计开始日期
     * @param endDate 统计结束日期
     * @param departmentId 科室ID（可为null，null表示不筛选）
     * @param doctorId 医生ID（可为null，null表示不筛选）
     * @return 符合条件的就诊总次数
     */
    @Override
    public long countTreatmentVisits(LocalDate startDate, LocalDate endDate, Integer departmentId, Integer doctorId) {
        List<Treatment> allTreatments = treatmentService.findAll();
        LocalDateTime startDateTime = startDate.atStartOfDay();
        LocalDateTime endDateTime = endDate.atTime(23, 59, 59);

        // 筛选符合条件的就诊记录并统计数量
        return allTreatments.stream()
                .filter(treatment -> {
                    // 判断就诊时间是否在指定范围内
                    LocalDateTime treatmentTime = treatment.getTreatmentTime();
                    boolean timeMatch = treatmentTime.isAfter(startDateTime) && treatmentTime.isBefore(endDateTime);

                    if (!timeMatch) return false;

                    // 匹配医生ID（null表示不筛选）
                    boolean doctorMatch = doctorId == null || treatment.getDoctorId().equals(doctorId);
                    // 匹配科室ID（null表示不筛选）
                    boolean departmentMatch = departmentId == null;
                    if (!departmentMatch) {
                        // 通过医生ID获取医生信息，再匹配科室ID
                        var doctor = employeeService.findById(treatment.getDoctorId());
                        departmentMatch = doctor != null && doctor.getDepartmentId().equals(departmentId);
                    };

                    return doctorMatch && departmentMatch;
                })
                .count();
    }
}