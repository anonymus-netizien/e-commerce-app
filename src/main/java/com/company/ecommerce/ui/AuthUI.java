package com.company.ecommerce.ui;

import com.company.ecommerce.controller.AuthController;
import com.company.ecommerce.enums.Gender;
import com.company.ecommerce.model.Address;
import com.company.ecommerce.model.Customer;

public class AuthUI {

    private AuthController authController;

    public AuthUI(AuthController authController) {
        this.authController = authController;
    }

    public void signup() {
        try {
            // =========================
            // STEP 1: BASIC DETAILS
            // =========================
            System.out.println("\nEnter your Details: ");

            int id = InputUtil.getInt("Enter your ID: ");
            String name = InputUtil.getString("Enter your name: ");
            String email = InputUtil.getString("Enter your email: ");
            String phoneNumber = InputUtil.getString("Enter your phone number: ");
            String password = InputUtil.getString("Enter your password: ");
            byte age = InputUtil.getByte("Enter your age: ");

            Gender gender = Gender.valueOf(InputUtil.getString("Enter your gender: ").toUpperCase());

            // =========================
            // STEP 2: ADDRESS DETAILS
            // =========================
            Address residential = readAddress("Residential");

            String same = InputUtil.getString("Is Shipping address same as Residential? (yes/no): ").trim();

            Address shipping;
            if (same.equalsIgnoreCase("yes")) {
                shipping = residential;
            } else {
                shipping = readAddress("Shipping");
            }

            // =========================
            // BUILD CUSTOMER
            // =========================
            Customer customer = Customer.builder()
                    .id(id)
                    .name(name)
                    .email(email)
                    .phoneNo(phoneNumber)
                    .password(password)
                    .age(age)
                    .gender(gender)
                    .residentialAddress(residential)
                    .shippingAddress(shipping)
                    .build();

            // call controller/service
            Customer savedCustomer = authController.signup(customer);

            System.out.println("Welcome " + savedCustomer.getGender().getSalutation() + savedCustomer.getName() + "✅ Registration Successful");

        } catch (Exception e) {
            System.out.println("❌ " + e.getMessage());
        }
    }

    public void login() {
        try {
            String email = InputUtil.getString("Enter your email: ");
            String password = InputUtil.getString("Enter your password: ");

            Customer customer = authController.getCustomerByEmail(email);

            if (!customer.getPassword().equals(password)) {
                System.out.println("❌ Invalid credentials");
                return;
            }

            System.out.println("Welcome, " + customer.getGender().getSalutation() + customer.getName());

            new DashboardUI(customer).show();

        } catch (Exception e) {
            System.out.println("❌ Login failed: " + e.getMessage());
        }
    }

    private Address readAddress(String addressData) {
        System.out.println("\nEnter " + addressData + " Address: ");

        return Address.builder()
                .houseNo(InputUtil.getString("Enter House Number: "))
                .street(InputUtil.getString("Enter Street: "))
                .area(InputUtil.getString("Enter Area: "))
                .city(InputUtil.getString("Enter City: "))
                .pincode(InputUtil.getInt("Enter Pincode: "))
                .build();
    }
}
