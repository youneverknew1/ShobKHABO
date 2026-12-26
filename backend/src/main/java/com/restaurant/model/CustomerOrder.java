package com.restaurant.model;

import jakarta.persistence.*;
import java.util.*;

@Entity
public class CustomerOrder {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String customerName;
    private String customerEmail;
    private Integer tableNumber;
    private Boolean received = false;
    private double total;

    @ElementCollection(fetch = FetchType.EAGER)
    private List<OrderItem> items = new ArrayList<>();

    protected CustomerOrder() {}

    public CustomerOrder(Customer customer, int tableNumber) {
        this.customerName = customer.getName();
        this.customerEmail = customer.getEmail();
        this.tableNumber = tableNumber;
    }

    public void addItem(OrderItem item) {
        items.add(item);
        total += item.getPrice() * item.getQuantity();
    }

    public void markReceived() { received = true; }

    public int getId() { return id; }
    public String getCustomerName() { return customerName; }
    public String getCustomerEmail() { return customerEmail; }
    public Integer getTableNumber() { return tableNumber; }
    public boolean isReceived() { return Boolean.TRUE.equals(received); }
    public double getTotal() { return total; }
    public List<OrderItem> getItems() { return items; }
}