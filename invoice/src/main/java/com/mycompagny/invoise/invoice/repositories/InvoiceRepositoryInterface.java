package com.mycompagny.invoise.invoice.repositories;

import com.mycompagny.invoise.core.entities.invoice.Invoice;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.repository.CrudRepository;

public interface InvoiceRepositoryInterface extends CrudRepository<Invoice, String> {

}
