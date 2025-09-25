package com.mycompagny.invoise.core.entities.invoice;

import com.mycompagny.invoise.core.entities.customer.Customer;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
//@NamedEntityGraph(name = "invoice.customer", attributeNodes = @NamedAttributeNode("customer"))
public class Invoice {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name =  "INVOICE_NUMBER", columnDefinition = "BIGINT")
    private String number;
    @Column(length = 13)
    private String orderNumber;
    private Long idCustomer;
    @Transient
    private Customer customer;
    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "INVOICE_NUMBER", nullable = false)
    private List<InvoiceLine> lines=new ArrayList<>();

    public Invoice(String orderNumber, String number, Customer customer) {
        this.orderNumber = orderNumber;
        this.number = number;
        this.customer = customer;
    }

    public Invoice() {
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }


    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public List<InvoiceLine> getLines() {
        return lines;
    }

    public void setLines(List<InvoiceLine> lines) {
        this.lines = lines;
    }
    public Long getIdCustomer() {
        return idCustomer;
    }

    public void setIdCustomer(Long idCustomer) {
        this.idCustomer = idCustomer;
    }

}
