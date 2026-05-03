package com.company.ecommerce.factory;

import com.company.ecommerce.controller.AuthController;
import com.company.ecommerce.controller.CustomerController;
import com.company.ecommerce.controller.OrderController;
import com.company.ecommerce.controller.ProductController;
import com.company.ecommerce.model.Customer;
import com.company.ecommerce.repository.CustomerRepository;
import com.company.ecommerce.repository.OrderRepository;
import com.company.ecommerce.repository.ProductRepository;
import com.company.ecommerce.service.*;
import com.company.ecommerce.ui.AuthUI;
import com.company.ecommerce.ui.CustomerUI;
import com.company.ecommerce.ui.DashboardUI;
import com.company.ecommerce.ui.ProductUI;
import com.company.ecommerce.util.CsvParser;

import java.io.IOException;

public class AppFactory {

    // =========================
    // CORE SINGLETON
    // =========================
    private static CsvParser csvParser;

    // =========================
    // AUTH FLOW
    // =========================
    private static AuthService authService;
    private static AuthController authController;
    private static AuthUI authUI;

    // =========================
    // CUSTOMER FLOW
    // =========================
    private static CustomerRepository customerRepository;
    private static CustomerService customerService;
    private static CustomerController customerController;
    private static CustomerUI customerUI;
    private static DashboardUI dashboardUI;

    // =========================
    // PRODUCT FLOW
    // =========================
    private static ProductRepository productRepository;
    private static ProductService productService;
    private static ProductController productController;
    private static ProductUI productUI;

    // =========================
    // ORDER FLOW
    // =========================
    private static OrderRepository orderRepository;
    private static OrderService orderService;
    private static OrderController orderController;

    // =========================
    // CSV READER DEPENDENCIES
    // =========================
    public static CsvParser getCsvParser() {
        if (csvParser == null) {
            csvParser = new CsvParser();
        }
        return csvParser;
    }

    // =========================
    // CUSTOMER DEPENDENCIES
    // =========================
    public static CustomerRepository getCustomerRepository() throws IOException {
        if (customerRepository == null) {
            customerRepository = new CustomerRepository(getCsvParser());
        }
        return customerRepository;
    }

    public static CustomerService getCustomerService() throws IOException {
        if (customerService == null) {
            customerService = new CustomerServiceImpl(getCustomerRepository());
        }
        return customerService;
    }

    public static CustomerController getCustomerController() throws IOException {
        if (customerController == null) {
            customerController = new CustomerController(getCustomerService());
        }
        return customerController;
    }

    public static CustomerUI getCustomerUI(Customer customer) {
        if (customerUI == null)
            customerUI = new CustomerUI(customer);
        return customerUI;
    }

    public static DashboardUI getDashboardUI(Customer customer) {
        if (dashboardUI == null)
            dashboardUI = new DashboardUI(customer);
        return dashboardUI;
    }

    // =========================
    // AUTH DEPENDENCIES
    // =========================
    public static AuthService getAuthService() throws IOException {
        if (authService == null) {
            authService = new AuthServiceImpl(getCustomerService());
        }
        return authService;
    }

    public static AuthController getAuthController() throws IOException {
        if (authController == null) {
            authController = new AuthController(getAuthService());
        }
        return authController;
    }

    public static AuthUI getAuthUI() throws IOException {
        if (authUI == null)
            authUI = new AuthUI(getAuthController());
        return authUI;
    }

    // =========================
    // PRODUCT DEPENDENCIES
    // =========================
    public static ProductRepository getProductRepository() throws IOException {
        if (productRepository == null) {
            productRepository = new ProductRepository(getCsvParser());
        }
        return productRepository;
    }

    public static ProductService getProductService() throws IOException {
        if (productService == null) {
            productService = new ProductServiceImpl(getProductRepository());
        }
        return productService;
    }

    public static ProductController getProductController() throws IOException {
        if (productController == null) {
            productController = new ProductController(getProductService());
        }
        return productController;
    }

    // =========================
    // ORDER DEPENDENCIES
    // =========================
    public static OrderRepository getOrderRepository() throws IOException {
        if (orderRepository == null) {
            orderRepository = new OrderRepository(getCsvParser());
        }
        return orderRepository;
    }

    public static OrderService getOrderService() throws IOException {
        if (orderService == null) {
            orderService = new OrderServiceImpl(getOrderRepository());
        }
        return orderService;
    }

    public static OrderController getOrderController() throws IOException {
        if (orderController == null) {
            orderController = new OrderController(getOrderService());
        }
        return orderController;
    }


}
