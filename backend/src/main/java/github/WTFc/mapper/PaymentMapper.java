package github.WTFc.mapper;

import github.WTFc.entity.Payment;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 缴费Mapper接口
 */
@Mapper
public interface PaymentMapper {

    @Select("SELECT * FROM payment ORDER BY payment_time DESC")
    List<Payment> findAll();

    @Select("SELECT * FROM payment WHERE id = #{id}")
    Payment findById(Integer id);

    @Select("SELECT * FROM payment WHERE treatment_id = #{treatmentId}")
    Payment findByTreatmentId(Integer treatmentId);

    @Insert("INSERT INTO payment(treatment_id, amount, medical_insurance_amount, self_pay_amount, payment_time, payment_method) " +
            "VALUES(#{treatmentId}, #{amount}, #{medicalInsuranceAmount}, #{selfPayAmount}, #{paymentTime}, #{paymentMethod})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Payment payment);

    @Update("UPDATE payment SET " +
            "treatment_id = #{treatmentId}, " +
            "amount = #{amount}, " +
            "medical_insurance_amount = #{medicalInsuranceAmount}, " +
            "self_pay_amount = #{selfPayAmount}, " +
            "payment_method = #{paymentMethod} " +
            "WHERE id = #{id}")
    void update(Payment payment);

    @Delete("DELETE FROM payment WHERE id = #{id}")
    void delete(Integer id);
}
