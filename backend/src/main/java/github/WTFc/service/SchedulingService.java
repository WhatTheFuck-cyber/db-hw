package github.WTFc.service;

import github.WTFc.entity.Scheduling;
import java.util.List;

/**
 * 排班服务接口
 */
public interface SchedulingService {

    /**
     * 查询所有排班
     * @return 排班列表
     */
    List<Scheduling> findAll();

    /**
     * 根据ID查询排班
     * @param id 排班ID
     * @return 排班信息
     */
    Scheduling findById(Integer id);

    /**
     * 添加排班
     * @param scheduling 排班信息
     */
    void addScheduling(Scheduling scheduling);

    /**
     * 更新排班信息
     * @param scheduling 排班信息
     */
    void updateScheduling(Scheduling scheduling);

    /**
     * 删除排班
     * @param id 排班ID
     */
    void deleteScheduling(Integer id);
}