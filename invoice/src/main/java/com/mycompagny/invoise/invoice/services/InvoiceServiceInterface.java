package com.mycompagny.invoise.invoice.services;

import com.mycompagny.invoise.core.entities.invoice.Invoice;
import com.mycompagny.invoise.invoice.repositories.InvoiceRepositoryInterface;

public interface InvoiceServiceInterface {
    Invoice createInvoice(Invoice invoice);
    Iterable<Invoice> getInvoiceList();
    Invoice getInvoiceNumber(String number);
    void setInvoiceRepositoryInterface(InvoiceRepositoryInterface invoiceRepositoryInterface);
}
