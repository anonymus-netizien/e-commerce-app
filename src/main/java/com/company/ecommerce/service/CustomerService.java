package com.company.ecommerce.service;

import com.company.ecommerce.exception.CustomerExistsException;
import com.company.ecommerce.exception.CustomerNotFoundException;
import com.company.ecommerce.model.Customer;

import java.util.List;

public interface CustomerService {

    //CREATE
    Customer registerCustomer(Customer customer) throws CustomerExistsException;

    //READ
    List<Customer> getAllCustomers();

    Customer getById(int id) throws CustomerNotFoundException;

    Customer getByEmail(String email) throws CustomerNotFoundException;

    Customer save(Customer customer) throws CustomerExistsException;

    //UPDATE
    Customer update(Customer customer) throws CustomerNotFoundException;

    //DELETE
    void delete(int id);


    boolean exists(String email) throws CustomerNotFoundException;

    Customer login(String email, String password) throws IllegalArgumentException;
}
