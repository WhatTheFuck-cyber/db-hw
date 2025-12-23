package github.WTFc.service;

import github.WTFc.entity.Invoice;
import java.util.List;

/**
 * 发票服务接口
 */
public interface InvoiceService {

    /**
     * 查询所有发票
     * @return 发票列表
     */
    List<Invoice> findAll();

    /**
     * 根据ID查询发票
     * @param id 发票ID
     * @return 发票信息
     */
    Invoice findById(Integer id);

    /**
     * 添加发票
     * @param invoice 发票信息
     */
    void addInvoice(Invoice invoice);

    /**
     * 更新发票信息
     * @param invoice 发票信息
     */
    void updateInvoice(Invoice invoice);

    /**
     * 删除发票
     * @param id 发票ID
     */
    void deleteInvoice(Integer id);
}