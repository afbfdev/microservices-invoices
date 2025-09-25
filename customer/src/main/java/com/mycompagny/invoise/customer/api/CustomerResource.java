package com.mycompagny.invoise.customer.api;

import com.mycompagny.invoise.core.entities.customer.Customer;
import com.mycompagny.invoise.customer.repository.CustomerRepositoryInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/customer")
public class CustomerResource {
    @Autowired
    private CustomerRepositoryInterface customerRepositoryInterface;

    public CustomerRepositoryInterface getCustomerRepositoryInterface() {
        return customerRepositoryInterface;
    }

    public void setCustomerRepositoryInterface(CustomerRepositoryInterface customerRepositoryInterface) {
        this.customerRepositoryInterface = customerRepositoryInterface;
    }

    @GetMapping("/{id}")
    public Customer get(@PathVariable("id") Long id){
        System.out.println("La méthode display invoice à été invoquée");
        return customerRepositoryInterface.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
}
