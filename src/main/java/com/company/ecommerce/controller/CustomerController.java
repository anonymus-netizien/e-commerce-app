package com.company.ecommerce.controller;

import com.company.ecommerce.exception.CustomerNotFoundException;
import com.company.ecommerce.model.Customer;
import com.company.ecommerce.service.CustomerService;

import java.io.IOException;
import java.util.List;

public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) throws IOException {
        this.customerService = customerService;
    }

    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    public Customer getCustomerById(int id) throws CustomerNotFoundException {
        return customerService.getById(id);
    }

    public Customer getCustomerByEmail(String email) throws CustomerNotFoundException {
        return customerService.getByEmail(email);
    }

    public Customer updateCustomer(Customer customer) throws Exception {
        return customerService.update(customer);
    }

    public void deleteCustomer(int id) throws Exception {
        customerService.delete(id);
    }
}
