package github.WTFc.service;

import github.WTFc.entity.Examination;
import java.util.List;

/**
 * 检查单服务接口
 */
public interface ExaminationService {

    /**
     * 查询所有检查单
     * @return 检查单列表
     */
    List<Examination> findAll();

    /**
     * 根据ID查询检查单
     * @param id 检查单ID
     * @return 检查单信息
     */
    Examination findById(Integer id);

    /**
     * 添加检查单
     * @param examination 检查单信息
     */
    void addExamination(Examination examination);

    /**
     * 更新检查单信息
     * @param examination 检查单信息
     */
    void updateExamination(Examination examination);

    /**
     * 删除检查单
     * @param id 检查单ID
     */
    void deleteExamination(Integer id);

    /**
     * 根据就诊ID查询检查单
     * @param treatmentId 就诊记录ID
     * @return 检查单列表
     */
    List<Examination> findByTreatmentId(Integer treatmentId);
}