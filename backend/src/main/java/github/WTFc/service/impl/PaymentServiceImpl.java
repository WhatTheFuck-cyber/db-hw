package github.WTFc.service.impl;

import github.WTFc.entity.Payment;
import github.WTFc.mapper.PaymentMapper;
import github.WTFc.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 缴费服务实现类
 */
@Service
public class PaymentServiceImpl implements PaymentService {

    @Autowired
    private PaymentMapper paymentMapper;

    @Override
    public List<Payment> findAll() {
        return paymentMapper.findAll();
    }

    @Override
    public Payment findById(Integer id) {
        return paymentMapper.findAll().stream()
                .filter(payment -> payment.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void addPayment(Payment payment) {
        paymentMapper.insert(payment);
    }

    @Override
    public void updatePayment(Payment payment) {
        paymentMapper.update(payment);
    }

    @Override
    public void deletePayment(Integer id) {
        paymentMapper.delete(id);
    }
}