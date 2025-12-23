package github.WTFc.service;

import github.WTFc.entity.Payment;
import java.util.List;

/**
 * 缴费服务接口
 */
public interface PaymentService {

    /**
     * 查询所有缴费记录
     * @return 缴费记录列表
     */
    List<Payment> findAll();

    /**
     * 根据ID查询缴费记录
     * @param id 缴费记录ID
     * @return 缴费记录信息
     */
    Payment findById(Integer id);

    /**
     * 添加缴费记录
     * @param payment 缴费记录信息
     */
    void addPayment(Payment payment);

    /**
     * 更新缴费记录信息
     * @param payment 缴费记录信息
     */
    void updatePayment(Payment payment);

    /**
     * 删除缴费记录
     * @param id 缴费记录ID
     */
    void deletePayment(Integer id);
}