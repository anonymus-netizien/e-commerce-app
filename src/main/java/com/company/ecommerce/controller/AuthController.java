package com.company.ecommerce.controller;

import com.company.ecommerce.exception.CustomerExistsException;
import com.company.ecommerce.exception.CustomerNotFoundException;
import com.company.ecommerce.exception.InvalidCredentialsException;
import com.company.ecommerce.model.Customer;
import com.company.ecommerce.service.AuthService;

import java.io.IOException;

public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) throws IOException {
        this.authService = authService;
    }

    // Authentication methods
    public Customer signup(Customer customer) throws CustomerExistsException {
        return authService.signup(customer);
    }

    public Customer login(String email, String password) throws InvalidCredentialsException {
        return authService.login(email, password);
    }

    // Customer lookup methods
    public Customer getCustomerByEmail(String email) throws CustomerNotFoundException {
        return authService.getCustomerByEmail(email);
    }
}
