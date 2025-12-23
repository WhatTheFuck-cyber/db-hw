package github.WTFc.controller;

import github.WTFc.exception.BusinessException;
import github.WTFc.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Map;
import java.math.BigDecimal;

/**
 * 报表管理控制器
 * 提供医院收费报表、营收统计、就诊人次统计等接口，支持按时间/科室/医生维度筛选
 *
 * @author （可补充作者信息）
 * @date （可补充日期信息）
 */
@RestController
@RequestMapping("/api/reports")
public class ReportController {

    @Autowired
    private ReportService reportService;

    /**
     * 生成收费明细报表
     * 支持按时间范围、科室、医生多维度筛选收费数据，返回包含明细和汇总的完整报表
     *
     * @param startDate    统计起始日期（必填，格式：yyyy-MM-dd）
     * @param endDate      统计结束日期（必填，格式：yyyy-MM-dd）
     * @param departmentId 科室ID（可选，不传则不按科室筛选）
     * @param doctorId     医生ID（可选，不传则不按医生筛选；传值时建议同时传科室ID）
     * @return 收费报表数据Map，核心key说明：
     *         - totalAmount: 总收费金额（BigDecimal）
     *         - detailList: 收费明细列表（List<Map<String, Object>>）
     *         - departmentName: 筛选的科室名称（String，无则为null）
     *         - doctorName: 筛选的医生名称（String，无则为null）
     * @throws BusinessException 400 - 起始日期晚于结束日期 / 日期格式错误
     */
    /*@GetMapping("/charge")
    public Map<String, Object> generateChargeReport(
            @RequestParam String startDate,
            @RequestParam String endDate,
            @RequestParam(required = false) Integer departmentId,
            @RequestParam(required = false) Integer doctorId) {
        try {
            // 转换日期格式
            LocalDate start = LocalDate.parse(startDate);
            LocalDate end = LocalDate.parse(endDate);

            // 验证日期范围
            if (start.isAfter(end)) {
                throw new BusinessException(400, "起始日期不能晚于结束日期");
            }

            // 生成报表
            return reportService.generateChargeReport(start, end);
        } catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            throw new BusinessException(400, "日期格式错误，请使用yyyy-MM-dd格式");
        }
    }*/

    /**
     * 查询医院整体营收统计
     * 按时间范围计算医院总营收，包含药品、诊疗、检查等收费类型的拆分数据
     *
     * @param startDate 统计起始日期（必填，格式：yyyy-MM-dd）
     * @param endDate   统计结束日期（必填，格式：yyyy-MM-dd）
     * @return 营收统计Map，核心key说明：
     *         - totalRevenue: 医院总营收（BigDecimal）
     *         - drugRevenue: 药品营收（BigDecimal）
     *         - treatmentRevenue: 诊疗营收（BigDecimal）
     *         - examinationRevenue: 检查营收（BigDecimal）
     * @throws BusinessException 400 - 起始日期晚于结束日期 / 日期格式错误
     */
    @GetMapping("/revenue")
    public Map<String, BigDecimal> calculateHospitalRevenue(
            @RequestParam String startDate,
            @RequestParam String endDate) {
        try {
            // 转换日期格式
            LocalDate start = LocalDate.parse(startDate);
            LocalDate end = LocalDate.parse(endDate);

            // 验证日期范围
            if (start.isAfter(end)) {
                throw new BusinessException(400, "起始日期不能晚于结束日期");
            }

            // 计算营收
            return reportService.calculateHospitalRevenue(start, end);
        } catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            throw new BusinessException(400, "日期格式错误，请使用yyyy-MM-dd格式");
        }
    }

    /**
     * 按科室统计营收数据
     * 统计指定时间范围内各科室的营收分布情况，返回科室-营收的键值对
     *
     * @param startDate 统计起始日期（必填，格式：yyyy-MM-dd）
     * @param endDate   统计结束日期（必填，格式：yyyy-MM-dd）
     * @return 科室营收Map，key为科室名称/ID（String），value为对应科室营收（BigDecimal）
     * @throws BusinessException 400 - 起始日期晚于结束日期 / 日期格式错误
     */
    @GetMapping("/revenue/department")
    public Map<String, BigDecimal> calculateRevenueByDepartment(
            @RequestParam String startDate,
            @RequestParam String endDate) {
        try {
            // 转换日期格式
            LocalDate start = LocalDate.parse(startDate);
            LocalDate end = LocalDate.parse(endDate);

            // 验证日期范围
            if (start.isAfter(end)) {
                throw new BusinessException(400, "起始日期不能晚于结束日期");
            }

            // 按科室统计营收
            return reportService.calculateRevenueByDepartment(start, end);
        } catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            throw new BusinessException(400, "日期格式错误，请使用yyyy-MM-dd格式");
        }
    }

    /**
     * 按医生统计营收数据
     * 统计指定时间范围内各医生的营收贡献情况，返回医生-营收的键值对
     *
     * @param startDate 统计起始日期（必填，格式：yyyy-MM-dd）
     * @param endDate   统计结束日期（必填，格式：yyyy-MM-dd）
     * @return 医生营收Map，key为医生姓名/ID（String），value为对应医生营收（BigDecimal）
     * @throws BusinessException 400 - 起始日期晚于结束日期 / 日期格式错误
     */
    @GetMapping("/revenue/doctor")
    public Map<String, BigDecimal> calculateRevenueByDoctor(
            @RequestParam String startDate,
            @RequestParam String endDate) {
        try {
            // 转换日期格式
            LocalDate start = LocalDate.parse(startDate);
            LocalDate end = LocalDate.parse(endDate);

            // 验证日期范围
            if (start.isAfter(end)) {
                throw new BusinessException(400, "起始日期不能晚于结束日期");
            }

            // 按医生统计营收
            return reportService.calculateRevenueByDoctor(start, end);
        } catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            throw new BusinessException(400, "日期格式错误，请使用yyyy-MM-dd格式");
        }
    }

    /**
     * 统计就诊人次
     * 支持按时间范围、科室、医生筛选，返回符合条件的总就诊人次
     *
     * @param startDate    统计起始日期（必填，格式：yyyy-MM-dd）
     * @param endDate      统计结束日期（必填，格式：yyyy-MM-dd）
     * @param departmentId 科室ID（可选，不传则不按科室筛选）
     * @param doctorId     医生ID（可选，不传则不按医生筛选）
     * @return 符合条件的就诊总人次（long，无数据则返回0）
     * @throws BusinessException 400 - 起始日期晚于结束日期 / 日期格式错误
     */
    @GetMapping("/visits")
    public long countTreatmentVisits(
            @RequestParam String startDate,
            @RequestParam String endDate,
            @RequestParam(required = false) Integer departmentId,
            @RequestParam(required = false) Integer doctorId) {
        try {
            // 转换日期格式
            LocalDate start = LocalDate.parse(startDate);
            LocalDate end = LocalDate.parse(endDate);

            // 验证日期范围
            if (start.isAfter(end)) {
                throw new BusinessException(400, "起始日期不能晚于结束日期");
            }

            // 统计就诊人次
            return reportService.countTreatmentVisits(start, end, departmentId, doctorId);
        } catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            throw new BusinessException(400, "日期格式错误，请使用yyyy-MM-dd格式");
        }
    }
}