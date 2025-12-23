package github.WTFc.service.impl;

import github.WTFc.entity.Invoice;
import github.WTFc.mapper.InvoiceMapper;
import github.WTFc.service.InvoiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 发票服务实现类
 */
@Service
public class InvoiceServiceImpl implements InvoiceService {

    @Autowired
    private InvoiceMapper invoiceMapper;

    @Override
    public List<Invoice> findAll() {
        return invoiceMapper.findAll();
    }

    @Override
    public Invoice findById(Integer id) {
        return invoiceMapper.findAll().stream()
                .filter(invoice -> invoice.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void addInvoice(Invoice invoice) {
        invoiceMapper.insert(invoice);
    }

    @Override
    public void updateInvoice(Invoice invoice) {
        invoiceMapper.update(invoice);
    }

    @Override
    public void deleteInvoice(Integer id) {
        invoiceMapper.delete(id);
    }
}