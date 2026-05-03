package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final Map<Long, Customer> customers = new HashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public CustomerController() {
        // Pre-load some sample data
        Customer c1 = new Customer(idCounter.getAndIncrement(), "Rahul Sharma", "rahul@test.com", "Mumbai");
        Customer c2 = new Customer(idCounter.getAndIncrement(), "Priya Singh", "priya@test.com", "Delhi");
        customers.put(c1.getId(), c1);
        customers.put(c2.getId(), c2);
    }

    @GetMapping
    public List<Customer> getAll() {
        return new ArrayList<>(customers.values());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getById(@PathVariable Long id) {
        Customer c = customers.get(id);
        if (c == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(c);
    }

    @PostMapping
    public ResponseEntity<Customer> create(@RequestBody Customer customer) {
        customer.setId(idCounter.getAndIncrement());
        customers.put(customer.getId(), customer);
        return ResponseEntity.status(HttpStatus.CREATED).body(customer);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Customer> update(@PathVariable Long id, @RequestBody Customer customer) {
        if (!customers.containsKey(id)) return ResponseEntity.notFound().build();
        customer.setId(id);
        customers.put(id, customer);
        return ResponseEntity.ok(customer);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (customers.remove(id) == null) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }
}
