package com.mycompagny.invoise.invoice.api;

import com.mycompagny.invoise.core.entities.customer.Address;
import com.mycompagny.invoise.core.entities.customer.Customer;
import com.mycompagny.invoise.core.entities.invoice.Invoice;
import com.mycompagny.invoise.invoice.services.InvoiceServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.publisher.ParallelFlux;
import reactor.core.scheduler.Scheduler;
import reactor.core.scheduler.Schedulers;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/invoice")
public class InvoiceResource {
   @Autowired
  private InvoiceServiceInterface serviceInterface;
   @Autowired
   private RestTemplate restTemplate;
   @Autowired
   private WebClient.Builder webClientBuilder;

//   @PostMapping("")
//    public Invoice create(@RequestBody Invoice invoice){
//       return serviceInterface.createInvoice(invoice);
//    }

    @GetMapping
    public ParallelFlux<Invoice> list(){
        System.out.println("La méthode display home à été invoquée");
        List<Mono<Invoice>> invoiceMonos = new ArrayList<>();
        final WebClient webClient = webClientBuilder.baseUrl("http://customer-service").build();
       Iterable<Invoice>  invoices = serviceInterface.getInvoiceList();
       invoices.forEach(invoice -> {
          invoiceMonos.add(webClient.get().uri("/customer/"+invoice.getIdCustomer())
                  .retrieve()
                  .bodyToMono(Customer.class)
                  .map(customer -> {
                      invoice.setCustomer(customer);
                      return invoice;
                  }))  ;
//           invoice.setCustomer(restTemplate.getForObject("/customer/"+invoice.getIdCustomer(), Customer.class));
       });
       final Flux<Invoice> invoiceFlux = Flux.concat(invoiceMonos);
       return invoiceFlux.parallel().runOn(Schedulers.boundedElastic());

    }

    @GetMapping("/{id}")
    public Invoice get(@PathVariable("id") String number){
        System.out.println("La méthode display invoice à été invoquée");
        Invoice invoice = serviceInterface.getInvoiceNumber(number);

        final WebClient webClient = webClientBuilder.baseUrl("http://customer-service").build();
        final Customer customer = webClient.get().uri("/customer/"+invoice.getIdCustomer())
                .retrieve()
                .bodyToMono(Customer.class)
                .block();
        final Address address =webClient.get().uri("/address/"+customer.getAddress().getId())
                .retrieve()
                .bodyToMono(Address.class)
                .block()
                ;
        customer.setAddress(address);
        invoice.setCustomer(customer);
        return invoice;
    }

//    @GetMapping("/create-form")
//    public String displayInvoiceCreateForm(@ModelAttribute InvoiceForm invoiceForm){
//        return "invoice-create-form";
//    }
public InvoiceServiceInterface getServiceInterface() {
    return serviceInterface;
}

    public void setServiceInterface(InvoiceServiceInterface serviceInterface) {
        this.serviceInterface = serviceInterface;
    }

    public RestTemplate getRestTemplate() {
        return restTemplate;
    }

    public void setRestTemplate(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }
}
