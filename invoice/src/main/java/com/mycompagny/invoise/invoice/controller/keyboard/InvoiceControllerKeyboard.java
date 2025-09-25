package com.mycompagny.invoise.invoice.controller.keyboard;

import com.mycompagny.invoise.invoice.controller.InvoiceControllerInterface;
import com.mycompagny.invoise.core.entities.customer.Customer;
import com.mycompagny.invoise.core.entities.invoice.Invoice;
import com.mycompagny.invoise.invoice.services.InvoiceServiceInterface;


import java.util.Scanner;
//@Controller
public class InvoiceControllerKeyboard implements InvoiceControllerInterface {
    private InvoiceServiceInterface serviceInterface;

    public InvoiceServiceInterface getServiceInterface() {
        return serviceInterface;
    }

    public void setServiceInterface(InvoiceServiceInterface serviceInterface) {
        this.serviceInterface = serviceInterface;
    }

    public String createInvoice(Invoice invoice){
        System.out.println("What is the customer name?");
        Scanner sc = new Scanner(System.in);
        String customerName = sc.nextLine();
        invoice = new Invoice();
        Customer customer = new Customer(customerName);
        invoice.setCustomer(customer);
        serviceInterface.createInvoice(invoice);
        return null;
    }
}
