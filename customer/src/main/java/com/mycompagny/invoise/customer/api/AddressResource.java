package com.mycompagny.invoise.customer.api;

import com.mycompagny.invoise.core.entities.customer.Address;
import com.mycompagny.invoise.core.entities.customer.Customer;
import com.mycompagny.invoise.customer.repository.AddressRepositoryInterface;
import com.mycompagny.invoise.customer.repository.CustomerRepositoryInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/address")
public class AddressResource {
    @Autowired
    private AddressRepositoryInterface addressRepositoryInterface;

    public AddressRepositoryInterface getAddressRepositoryInterface() {
        return addressRepositoryInterface;
    }

    public void setAddressRepositoryInterface(AddressRepositoryInterface addressRepositoryInterface) {
        this.addressRepositoryInterface = addressRepositoryInterface;
    }

    @GetMapping("/{id}")
    public Address get(@PathVariable("id") Long id){
        System.out.println("La méthode display invoice à été invoquée");
        return addressRepositoryInterface.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
}
