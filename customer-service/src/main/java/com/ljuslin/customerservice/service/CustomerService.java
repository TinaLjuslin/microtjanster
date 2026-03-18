package com.ljuslin.customerservice.service;

import com.ljuslin.customerservice.model.Customer;
import com.ljuslin.customerservice.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository repo;
    public CustomerService(CustomerRepository repo) {
        this.repo = repo;
    }
    public List<Customer> getAllCustomers() {
        return repo.findAll();
    }

    public Customer createCustomer(Customer customer) {
        return repo.save(customer);
    }
}
