package com.restaurant.controller;

import com.restaurant.model.CustomerOrder;
import com.restaurant.service.OrderService;
import java.security.Principal;
import java.util.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService service;

    public OrderController(OrderService service) { this.service = service; }

    record NewOrder(Integer tableNumber, Map<Integer, Integer> cart) {}

    @GetMapping
    public List<CustomerOrder> mine(Principal user) {
        return service.mine(user.getName());
    }

    @PostMapping
    public CustomerOrder place(@RequestBody NewOrder r, Principal user) {
        return service.place(user.getName(), r.tableNumber(), r.cart());
    }

    @PutMapping("/{id}/received")
    public CustomerOrder received(@PathVariable("id") int id, Principal user) {
        return service.receive(id, user.getName());
    }
}