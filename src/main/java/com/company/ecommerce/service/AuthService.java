package com.company.ecommerce.service;

import com.company.ecommerce.exception.CustomerExistsException;
import com.company.ecommerce.exception.CustomerNotFoundException;
import com.company.ecommerce.exception.InvalidCredentialsException;
import com.company.ecommerce.model.Customer;

public interface AuthService {

    Customer signup(Customer customer) throws CustomerExistsException;

    Customer login(String email, String password) throws InvalidCredentialsException;

    Customer getCustomerByEmail(String email) throws CustomerNotFoundException;
}
