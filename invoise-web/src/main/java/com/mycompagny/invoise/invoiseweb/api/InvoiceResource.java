package com.mycompagny.invoise.invoiseweb.api;

import com.mycompagny.invoise.core.entities.invoice.Invoice;
import com.mycompagny.invoise.core.services.InvoiceServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/invoice")
public class InvoiceResource {
    @Autowired
    private InvoiceServiceInterface serviceInterface;


    public InvoiceServiceInterface getServiceInterface() {
        return serviceInterface;
    }

    public void setServiceInterface(InvoiceServiceInterface serviceInterface) {
        this.serviceInterface = serviceInterface;
    }

   @PostMapping("")
    public Invoice create(@RequestBody Invoice invoice){
       return serviceInterface.createInvoice(invoice);
    }

    @GetMapping
    public Iterable<Invoice> list(){
        System.out.println("La méthode display home à été invoquée");
        return serviceInterface.getInvoiceList();
    }

    @GetMapping("/{id}")
    public Invoice get(@PathVariable("id") String number){
        System.out.println("La méthode display invoice à été invoquée");
        return serviceInterface.getInvoiceNumber(number);
    }

//    @GetMapping("/create-form")
//    public String displayInvoiceCreateForm(@ModelAttribute InvoiceForm invoiceForm){
//        return "invoice-create-form";
//    }
}
