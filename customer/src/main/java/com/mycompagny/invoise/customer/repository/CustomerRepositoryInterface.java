package com.mycompagny.invoise.customer.repository;

import com.mycompagny.invoise.core.entities.customer.Customer;
import org.springframework.data.repository.CrudRepository;

public interface CustomerRepositoryInterface extends CrudRepository<Customer, Long> {
//    Invoice create(Invoice invoice);
//    List<Invoice> invoices();
//    Invoice getById(String number);
}
