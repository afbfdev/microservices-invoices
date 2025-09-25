package com.mycompagny.invoise.invoice.services.number;

import com.mycompagny.invoise.core.entities.invoice.Invoice;
import com.mycompagny.invoise.invoice.repositories.InvoiceRepositoryInterface;
import com.mycompagny.invoise.invoice.services.InvoiceServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class InvoiceServiceNumber implements InvoiceServiceInterface {
    @Autowired
    private InvoiceRepositoryInterface invoiceRepositoryInterface;
    @Autowired
//    CustomerRepositoryInterface customerRepositoryInterface;

    public InvoiceRepositoryInterface getInvoiceRepositoryInterface() {
        return invoiceRepositoryInterface;
    }

    public void setInvoiceRepositoryInterface(InvoiceRepositoryInterface invoiceRepositoryInterface) {
        this.invoiceRepositoryInterface = invoiceRepositoryInterface;
    }

    @Transactional
    public Invoice createInvoice(Invoice invoice) {
//        customerRepositoryInterface.save(invoice.getCustomer());
        return invoiceRepositoryInterface.save(invoice);
    }

    @Override
    public Iterable<Invoice> getInvoiceList() {
        return invoiceRepositoryInterface.findAll();
    }

    @Override
    public Invoice getInvoiceNumber(String number) {
        return invoiceRepositoryInterface.findById(number).orElseThrow();
    }
}
