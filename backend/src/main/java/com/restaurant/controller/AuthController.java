package com.restaurant.controller;

import com.restaurant.service.CustomerService;
import java.security.Principal;
import java.util.Map;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class AuthController {
    private final CustomerService service;

    public AuthController(CustomerService service) { this.service = service; }

    record SignUp(String name, String email, String password) {}

    @PostMapping("/register")
    public void register(@RequestBody SignUp r) {
        service.register(r.name(), r.email(), r.password());
    }

    @GetMapping("/me")
    public Map<String, String> me(Principal user) {
        return Map.of("name", service.find(user.getName()).getName());
    }
}