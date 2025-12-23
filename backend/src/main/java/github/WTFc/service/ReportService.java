package github.WTFc.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

/**
 * 报表服务层接口
 * 定义医院收费、营收、就诊量等核心数据的统计与报表生成规范
 *
 * @author （可补充作者信息）
 * @date （可补充日期信息）
 */
public interface ReportService {

    /**
     * 生成收费明细报表
     * 支持按时间范围、科室、医生多维度筛选，返回包含明细和汇总的完整报表数据
     *
     * @param startDate    统计起始日期（非空，格式：yyyy-MM-dd）
     * @param endDate      统计结束日期（非空，需晚于/等于起始日期）
     * @param departmentId 科室ID（可选，null表示不按科室筛选）
     * @param doctorId     医生ID（可选，null表示不按医生筛选；若传值则departmentId建议非空）
     * @return 收费报表数据Map，核心key说明：
     *         - totalAmount: 总收费金额（BigDecimal）
     *         - detailList: 收费明细列表（List<Map<String, Object>>）
     *         - departmentName: 筛选的科室名称（String，无则为null）
     *         - doctorName: 筛选的医生名称（String，无则为null）
     * @throws IllegalArgumentException 若startDate/endDate为空，或endDate早于startDate时抛出
     */
    //Map<String, Object> generateChargeReport(LocalDate startDate, LocalDate endDate);

    /**
     * 统计医院整体营收
     * 按时间范围计算医院的总营收数据，包含不同收费类型的拆分
     *
     * @param startDate 统计起始日期（非空）
     * @param endDate   统计结束日期（非空，需晚于/等于起始日期）
     * @return 营收统计Map，核心key说明：
     *         - totalRevenue: 医院总营收（BigDecimal）
     *         - drugRevenue: 药品营收（BigDecimal）
     *         - treatmentRevenue: 诊疗营收（BigDecimal）
     *         - examinationRevenue: 检查营收（BigDecimal）
     * @throws IllegalArgumentException 若startDate/endDate为空，或endDate早于startDate时抛出
     */
    Map<String, BigDecimal> calculateHospitalRevenue(LocalDate startDate, LocalDate endDate);

    /**
     * 按科室统计营收
     * 统计指定时间范围内各科室的营收分布情况
     *
     * @param startDate 统计起始日期（非空）
     * @param endDate   统计结束日期（非空，需晚于/等于起始日期）
     * @return 科室营收Map，key为科室名称/ID（String），value为对应科室营收（BigDecimal）
     * @throws IllegalArgumentException 若startDate/endDate为空，或endDate早于startDate时抛出
     */
    Map<String, BigDecimal> calculateRevenueByDepartment(LocalDate startDate, LocalDate endDate);

    /**
     * 按医生统计营收
     * 统计指定时间范围内各医生的营收贡献情况
     *
     * @param startDate 统计起始日期（非空）
     * @param endDate   统计结束日期（非空，需晚于/等于起始日期）
     * @return 医生营收Map，key为医生姓名/ID（String），value为对应医生营收（BigDecimal）
     * @throws IllegalArgumentException 若startDate/endDate为空，或endDate早于startDate时抛出
     */
    Map<String, BigDecimal> calculateRevenueByDoctor(LocalDate startDate, LocalDate endDate);

    /**
     * 统计就诊人次
     * 支持按时间范围、科室、医生筛选，返回符合条件的总就诊人次
     *
     * @param startDate    统计起始日期（非空）
     * @param endDate      统计结束日期（非空，需晚于/等于起始日期）
     * @param departmentId 科室ID（可选，null表示不按科室筛选）
     * @param doctorId     医生ID（可选，null表示不按医生筛选）
     * @return 符合条件的就诊总人次（long，无数据则返回0）
     * @throws IllegalArgumentException 若startDate/endDate为空，或endDate早于startDate时抛出
     */
    long countTreatmentVisits(LocalDate startDate, LocalDate endDate, Integer departmentId, Integer doctorId);
}