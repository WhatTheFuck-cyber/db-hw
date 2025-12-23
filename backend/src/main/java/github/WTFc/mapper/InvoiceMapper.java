package github.WTFc.mapper;

import github.WTFc.entity.Invoice;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 发票Mapper接口
 */
@Mapper
public interface InvoiceMapper {

    @Select("SELECT * FROM invoice ORDER BY issue_time DESC")
    List<Invoice> findAll();

    @Select("SELECT * FROM invoice WHERE id = #{id}")
    Invoice findById(Integer id);

    @Select("SELECT * FROM invoice WHERE payment_id = #{paymentId}")
    Invoice findByPaymentId(Integer paymentId);

    @Select("SELECT * FROM invoice WHERE invoice_no = #{invoiceNo}")
    Invoice findByInvoiceNo(String invoiceNo);

    @Insert("INSERT INTO invoice(payment_id, invoice_no, issue_time, type, status) " +
            "VALUES(#{paymentId}, #{invoiceNo}, #{issueTime}, #{type}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Invoice invoice);

    @Update("UPDATE invoice SET " +
            "payment_id = #{paymentId}, " +
            "invoice_no = #{invoiceNo}, " +
            "type = #{type}, " +
            "status = #{status} " +
            "WHERE id = #{id}")
    void update(Invoice invoice);

    @Delete("DELETE FROM invoice WHERE id = #{id}")
    void delete(Integer id);
}
