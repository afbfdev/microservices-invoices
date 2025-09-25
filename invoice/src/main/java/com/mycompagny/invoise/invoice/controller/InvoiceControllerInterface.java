package com.mycompagny.invoise.invoice.controller;

import com.mycompagny.invoise.core.entities.invoice.Invoice;
import com.mycompagny.invoise.invoice.services.InvoiceServiceInterface;


public interface InvoiceControllerInterface {
    String createInvoice(Invoice invoice);
    void setServiceInterface(InvoiceServiceInterface serviceInterface);
}
