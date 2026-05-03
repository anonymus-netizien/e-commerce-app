package com.company.ecommerce.util;

import com.company.ecommerce.enums.*;
import com.company.ecommerce.model.Address;
import com.company.ecommerce.model.Customer;
import com.company.ecommerce.model.Order;
import com.company.ecommerce.model.Product;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.List;

public class CsvParser {
    /* Method to convert products.csv file into List of Products
        -Method Name
        -Arguments
        -return type
        -Access Modifier
     */

    //Products Parser
    public List<Product> getProductsFromCsv() throws IOException {
        InputStream is = getClass()
                .getClassLoader()
                .getResourceAsStream("products.csv");

        if (is == null) {
            throw new RuntimeException("❌ products.csv not found in resources");
        }

        //Try-with-resource
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(is, StandardCharsets.UTF_8))) {
            return br.lines()
                    .skip(1) //Skip header
                    .map(this::parseProduct)
                    .toList();
        }
    }

    private Product parseProduct(String line) {
        String[] split = line.split(",");

        if (split.length < 9) {
            throw new RuntimeException("Invalid CSV row: " + line);
        }

        try {
            return Product.builder()
                    .id(Integer.parseInt(split[0].trim()))
                    .name(split[1].trim())
                    .maxRetailPrice(Integer.parseInt(split[2].trim()))
                    .discountPercentage(Float.parseFloat(split[3].trim()))
                    .rating(Integer.parseInt(split[4].trim()))
                    .isAvailable(Boolean.parseBoolean(split[5].trim()))
                    .company(split[6].trim())
                    .category(split[7].trim())
                    .manufacturedYear(Integer.parseInt(split[8].trim()))
                    .build();
        } catch (Exception e) {
            throw new RuntimeException("Error Parsing row: " + line, e);
        }
    }


    //Customers Parser
    public List<Customer> getCustomersFromCsv() throws IOException {
        InputStream is = getClass()
                .getClassLoader()
                .getResourceAsStream("customers.csv");

        if (is == null) {
            throw new RuntimeException("❌ customers.csv not found in resources");
        }

        //Try-with-resource
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(is, StandardCharsets.UTF_8))) {
            return br.lines()
                    .skip(1)
                    .map(this::parseCustomer)
                    .toList();
        }
    }

    private Customer parseCustomer(String line) {
        String[] split = line.split(",", -1);

        if (split.length != 13) {
            throw new RuntimeException("Invalid CSV row: " + line);
        }

        try {
            Address residential = parseAddress(split[11].trim());
            Address shipping = parseAddress(split[12].trim());
            return Customer.builder()
                    .id(Integer.parseInt(split[0].trim()))
                    .name(split[1].trim())
                    .email(split[2].trim())
                    .phoneNo(split[3].trim())
                    .password(split[4].trim())
                    .age(Byte.parseByte(split[5].trim()))
                    .gender(Gender.valueOf(split[6].trim().toUpperCase()))
                    .status(Status.valueOf(split[7].trim().toUpperCase()))
                    .membership(Membership.valueOf(split[8].trim().toUpperCase()))
                    .createdOn(parseDateTime(split[9].trim()))
                    .lastLoggedIn(parseDateTime(split[10].trim()))
                    .residentialAddress(residential)
                    .shippingAddress(shipping)
                    .build();
        } catch (Exception e) {
            throw new RuntimeException("Error Parsing row: " + line, e);
        }
    }


    //Orders Parser
    public List<Order> getOrdersFromCsv() throws IOException {
        InputStream is = getClass()
                .getClassLoader()
                .getResourceAsStream("orders.csv");

        if (is == null) {
            throw new RuntimeException("❌ orders.csv not found in resources");
        }

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(is, StandardCharsets.UTF_8))) {
            return br.lines()
                    .skip(1)
                    .map(this::parseOrder)
                    .toList();
        }
    }

    private Order parseOrder(String line) {
        String[] split = line.split(",", 9);

        if (split.length < 3) {
            throw new RuntimeException("Error Parsing row: " + line);
        }

        try {
            return Order.builder()
                    .id(Integer.parseInt(split[0].trim()))
                    .status(OrderStatus.valueOf(split[1].trim()))
                    .paymentMethod(PaymentMethod.valueOf(split[2].trim()))
                    .build();
        } catch (Exception e) {
            throw new RuntimeException("Error Parsing row: " + line, e);
        }

    }


    //Address Parser
    private Address parseAddress(String addressData) {
        if (addressData == null || addressData.isBlank()) return null;

        String[] parts = addressData.split("\\|");
        if (parts.length < 5) {
            throw new RuntimeException("Invalid addressData: " + addressData);
        }

        return Address.builder()
                .houseNo(parts[0].trim())
                .street(parts[1].trim())
                .area(parts[2].trim())
                .city(parts[3].trim())
                .pincode(Integer.parseInt(parts[4].trim()))
                .build();
    }

    private LocalDateTime parseDateTime(String dateTime) {
        if (dateTime == null || dateTime.isBlank()) {
            return null;
        }
        return LocalDateTime.parse(dateTime);
    }
}
