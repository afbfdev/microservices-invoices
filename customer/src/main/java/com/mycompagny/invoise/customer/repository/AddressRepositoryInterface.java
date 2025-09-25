package com.mycompagny.invoise.customer.repository;

import com.mycompagny.invoise.core.entities.customer.Address;
import org.springframework.data.repository.CrudRepository;

public interface AddressRepositoryInterface extends CrudRepository<Address, Long> {
//    Invoice create(Invoice invoice);
//    List<Invoice> invoices();
//    Invoice getById(String number);
}
