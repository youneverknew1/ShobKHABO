package com.restaurant.service;

import com.restaurant.model.*;
import com.restaurant.repository.*;
import java.util.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class OrderService {
    private final OrderRepository orders;
    private final MenuRepository menu;
    private final CustomerService customers;

    public OrderService(OrderRepository orders, MenuRepository menu, CustomerService customers) {
        this.orders = orders;
        this.menu = menu;
        this.customers = customers;
    }

    public List<CustomerOrder> mine(String email) {
        return orders.findByCustomerEmailOrderByIdDesc(email);
    }

    public CustomerOrder place(String email, Integer table, Map<Integer, Integer> cart) {
        if (table == null || table < 1 || cart == null || cart.isEmpty()) throw bad();
        CustomerOrder order = new CustomerOrder(customers.find(email), table);
        cart.forEach((id, qty) -> {
            if (qty == null || qty < 1) throw bad();
            MenuItem m = menu.findById(id).orElseThrow(this::bad);
            order.addItem(new OrderItem(m.getName(), m.getPrice(), qty));
        });
        return orders.save(order);
    }

    public CustomerOrder receive(int id, String email) {
        CustomerOrder order = orders.findById(id)
            .filter(o -> email.equals(o.getCustomerEmail()))
            .orElseThrow(this::bad);
        order.markReceived();
        return orders.save(order);
    }

    private ResponseStatusException bad() {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST);
    }
}