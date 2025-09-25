package com.mycompagny.invoise.invoice.controller.scan;

import com.mycompagny.invoise.invoice.controller.InvoiceControllerInterface;
import com.mycompagny.invoise.core.entities.customer.Customer;
import com.mycompagny.invoise.core.entities.invoice.Invoice;
import com.mycompagny.invoise.invoice.services.InvoiceServiceInterface;

//@Controller
public class InvoiceControllerDouchette implements InvoiceControllerInterface {

    private InvoiceServiceInterface serviceInterface;

    public InvoiceServiceInterface getServiceInterface() {
        return serviceInterface;
    }

    public void setServiceInterface(InvoiceServiceInterface serviceInterface) {
        this.serviceInterface = serviceInterface;
    }

    @Override
    public String createInvoice(Invoice invoice) {
        System.out.println("Usage of scanner");
        invoice = new Invoice();
        Customer customer = new Customer("Virgin Galactic" );
        invoice.setCustomer(customer);
        serviceInterface.createInvoice(invoice);
        return null;
    }
}
