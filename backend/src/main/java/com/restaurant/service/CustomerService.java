package com.restaurant.service;

import com.restaurant.model.Customer;
import com.restaurant.repository.CustomerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CustomerService implements UserDetailsService {
    private final CustomerRepository repo;
    private final PasswordEncoder encoder;

    public CustomerService(CustomerRepository repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    public void register(String name, String email, String password) {
        if (name == null || name.isBlank() || email == null || !email.contains("@")
                || password == null || password.length() < 6)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        String key = email.trim().toLowerCase();
        if (repo.findByEmail(key).isPresent())
            throw new ResponseStatusException(HttpStatus.CONFLICT);
        repo.save(new Customer(name.trim(), key, encoder.encode(password)));
    }

    public Customer find(String email) {
        return repo.findByEmail(email.trim().toLowerCase())
            .orElseThrow(() -> new UsernameNotFoundException("No account"));
    }

    @Override
    public UserDetails loadUserByUsername(String email) {
        Customer c = find(email);
        return User.withUsername(c.getEmail()).password(c.getPassword()).roles("CUSTOMER").build();
    }
}