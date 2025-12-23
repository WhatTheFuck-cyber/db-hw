package github.WTFc.controller;

import github.WTFc.exception.BusinessException;
import github.WTFc.entity.Scheduling;
import github.WTFc.service.SchedulingService;
import github.WTFc.service.EmployeeService;
import github.WTFc.service.ClinicRoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 排班管理控制器
 * 提供医生排班信息的查询、新增、修改、删除等接口，包含完整的参数校验逻辑
 *
 * @author （可补充作者信息）
 * @date （可补充日期信息）
 */
@RestController
@RequestMapping("/api/schedulings")
public class SchedulingController {

    @Autowired
    private SchedulingService schedulingService;

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private ClinicRoomService clinicRoomService;

    /**
     * 查询所有排班信息
     * 返回系统中所有的医生排班记录，无数据时返回空列表
     *
     * @return 排班信息列表（List<Scheduling>）
     */
    @GetMapping
    public List<Scheduling> getAllSchedulings() {
        return schedulingService.findAll();
    }

    /**
     * 根据ID查询单个排班信息
     *
     * @param id 排班ID（路径参数，非空）
     * @return 匹配的排班信息（Scheduling）
     * @throws BusinessException 404 - 排班ID不存在
     */
    @GetMapping("/{id}")
    public Scheduling getSchedulingById(@PathVariable Integer id) {
        Scheduling scheduling = schedulingService.findById(id);
        if (scheduling == null) {
            throw new BusinessException(404, "排班不存在");
        }
        return scheduling;
    }

    /**
     * 新增排班信息
     * 新增前会校验医生ID、诊室ID、时间范围的合法性，确保数据有效
     *
     * @param scheduling 排班信息（请求体，非空），核心字段说明：
     *                   - doctorId: 医生ID（必填）
     *                   - clinicRoomId: 诊室ID（必填）
     *                   - startTime: 排班开始时间（必填）
     *                   - endTime: 排班结束时间（必填）
     * @throws BusinessException 1. 医生ID为空 / 指定医生不存在；
     *                          2. 诊室ID为空 / 指定诊室不存在；
     *                          3. 排班时间范围为空 / 开始时间晚于结束时间
     */
    @PostMapping
    public void addScheduling(@RequestBody Scheduling scheduling) {
        // 验证医生ID
        if (scheduling.getDoctorId() == null) {
            throw new BusinessException("医生ID不能为空");
        }
        if (employeeService.findById(scheduling.getDoctorId()) == null) {
            throw new BusinessException("指定的医生不存在");
        }

        // 验证诊室ID
        if (scheduling.getClinicRoomId() == null) {
            throw new BusinessException("诊室ID不能为空");
        }
        if (clinicRoomService.findById(scheduling.getClinicRoomId()) == null) {
            throw new BusinessException("指定的诊室不存在");
        }

        // 验证时间范围
        if (scheduling.getStartTime() == null || scheduling.getEndTime() == null) {
            throw new BusinessException("排班时间范围不能为空");
        }
        if (scheduling.getStartTime().isAfter(scheduling.getEndTime())) {
            throw new BusinessException("开始时间不能晚于结束时间");
        }

        schedulingService.addScheduling(scheduling);
    }

    /**
     * 修改排班信息
     * 修改前会校验排班ID、医生ID、诊室ID、时间范围的合法性
     *
     * @param scheduling 排班信息（请求体，非空），核心字段说明：
     *                   - id: 排班ID（必填，用于定位要修改的排班）
     *                   - doctorId: 医生ID（必填）
     *                   - clinicRoomId: 诊室ID（必填）
     *                   - startTime: 排班开始时间（必填）
     *                   - endTime: 排班结束时间（必填）
     * @throws BusinessException 1. 排班ID为空；
     *                          2. 医生ID为空 / 指定医生不存在；
     *                          3. 诊室ID为空 / 指定诊室不存在；
     *                          4. 排班时间范围为空 / 开始时间晚于结束时间
     */
    @PutMapping
    public void updateScheduling(@RequestBody Scheduling scheduling) {
        if (scheduling.getId() == null) {
            throw new BusinessException("排班ID不能为空");
        }

        // 验证医生ID
        if (scheduling.getDoctorId() == null) {
            throw new BusinessException("医生ID不能为空");
        }
        if (employeeService.findById(scheduling.getDoctorId()) == null) {
            throw new BusinessException("指定的医生不存在");
        }

        // 验证诊室ID
        if (scheduling.getClinicRoomId() == null) {
            throw new BusinessException("诊室ID不能为空");
        }
        if (clinicRoomService.findById(scheduling.getClinicRoomId()) == null) {
            throw new BusinessException("指定的诊室不存在");
        }

        // 验证时间范围
        if (scheduling.getStartTime() == null || scheduling.getEndTime() == null) {
            throw new BusinessException("排班时间范围不能为空");
        }
        if (scheduling.getStartTime().isAfter(scheduling.getEndTime())) {
            throw new BusinessException("开始时间不能晚于结束时间");
        }

        schedulingService.updateScheduling(scheduling);
    }

    /**
     * 根据ID删除排班信息
     * 删除前会校验排班ID是否存在，避免删除不存在的记录
     *
     * @param id 排班ID（路径参数，非空）
     * @throws BusinessException 404 - 排班ID不存在
     */
    @DeleteMapping("/{id}")
    public void deleteScheduling(@PathVariable Integer id) {
        Scheduling scheduling = schedulingService.findById(id);
        if (scheduling == null) {
            throw new BusinessException(404, "排班不存在");
        }
        schedulingService.deleteScheduling(id);
    }
}