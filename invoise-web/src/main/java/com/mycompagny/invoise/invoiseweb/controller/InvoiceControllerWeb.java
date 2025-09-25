package com.mycompagny.invoise.invoiseweb.controller;

import com.mycompagny.invoise.core.entities.customer.Address;
import com.mycompagny.invoise.core.entities.customer.Customer;
import com.mycompagny.invoise.core.entities.invoice.Invoice;
import com.mycompagny.invoise.core.services.InvoiceServiceInterface;
import com.mycompagny.invoise.invoiseweb.form.InvoiceForm;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/invoice")
public class InvoiceControllerWeb{
    @Autowired
    private InvoiceServiceInterface serviceInterface;


    public InvoiceServiceInterface getServiceInterface() {
        return serviceInterface;
    }

    public void setServiceInterface(InvoiceServiceInterface serviceInterface) {
        this.serviceInterface = serviceInterface;
    }

    @PostMapping("/create")
    public String createInvoice(@Valid @ModelAttribute InvoiceForm invoiceForm, BindingResult bindingResult ){
        if (bindingResult.hasErrors()) {
            return "invoice-create-form";
        }
        Invoice invoice = new Invoice();
        Customer customer = new Customer(invoiceForm.getCustomerName());
        invoice.setCustomer(customer);
        Address address = new Address(invoiceForm.getStreetName(), invoiceForm.getStreetNumber(), invoiceForm.getZipCode(), invoiceForm.getCity(),invoiceForm.getCountry());
        customer.setAddress(address);
//        invoice.setOrderNumber(invoiceForm.getOrderNumber());
        serviceInterface.createInvoice(invoice);
        return "invoice-created";
    }

    @GetMapping("/home")
    public String displayHome(Model model){
        System.out.println("La méthode display home à été invoquée");
        model.addAttribute("invoices", serviceInterface.getInvoiceList());
        return "invoice-home";
    }
//    @GetMapping("/{id}")
//    public String displayInvoice(@PathVariable("id") String number, Model model){
//        System.out.println("La méthode display invoice à été invoquée");
//        model.addAttribute("invoice", serviceInterface.getInvoiceNumber(number));
//        return "invoice-details";
//    }

    @GetMapping("/create-form")
    public String displayInvoiceCreateForm(@ModelAttribute InvoiceForm invoiceForm){
        return "invoice-create-form";
    }
}
