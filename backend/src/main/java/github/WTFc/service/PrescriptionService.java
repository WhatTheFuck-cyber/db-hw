package github.WTFc.service;

import github.WTFc.entity.Prescription;
import java.util.List;

/**
 * 处方服务接口
 */
public interface PrescriptionService {

    /**
     * 查询所有处方
     * @return 处方列表
     */
    List<Prescription> findAll();

    /**
     * 根据ID查询处方
     * @param id 处方ID
     * @return 处方信息
     */
    Prescription findById(Integer id);

    /**
     * 添加处方
     * @param prescription 处方信息
     */
    void addPrescription(Prescription prescription);

    /**
     * 更新处方信息
     * @param prescription 处方信息
     */
    void updatePrescription(Prescription prescription);

    /**
     * 删除处方
     * @param id 处方ID
     */
    void deletePrescription(Integer id);

    /**
     * 根据就诊ID查询处方
     * @param treatmentId 就诊记录ID
     * @return 处方列表
     */
    List<Prescription> findByTreatmentId(Integer treatmentId);
}