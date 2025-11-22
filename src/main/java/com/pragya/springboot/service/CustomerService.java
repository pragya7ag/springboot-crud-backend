package com.pragya.springboot.service;

import com.pragya.springboot.entity.Customer;
import com.pragya.springboot.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    private final CustomerRepository repo;

    public CustomerService(CustomerRepository repo) {
        this.repo = repo;
    }

    public Customer create(Customer c) { return repo.save(c); }
    public List<Customer> findAll() { return repo.findAll(); }
    public Optional<Customer> findById(Long id) { return repo.findById(id); }
    public Customer update(Long id, Customer updated) {
        return repo.findById(id).map(c -> {
            c.setName(updated.getName());
            c.setEmail(updated.getEmail());
            return repo.save(c);
        }).orElseThrow(() -> new RuntimeException("Customer not found: " + id));
    }
    public void delete(Long id) { repo.deleteById(id); }
}
