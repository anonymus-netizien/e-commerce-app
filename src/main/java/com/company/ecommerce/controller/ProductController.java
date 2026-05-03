package com.company.ecommerce.controller;

import com.company.ecommerce.exception.ProductExistsException;
import com.company.ecommerce.exception.ProductNotFoundException;
import com.company.ecommerce.model.Product;
import com.company.ecommerce.service.ProductService;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) throws IOException {
        this.productService = productService;
    }

    // CRUD methods
    public Product saveProduct(Product product) throws ProductExistsException {
        return productService.save(product);
    }

    public Product getById(int id) throws ProductNotFoundException {
        return productService.getById(id);
    }

    public List<Product> getAllProducts() {
        return productService.getAll();
    }

    public Product updateProduct(int id, Product product) throws ProductNotFoundException {
        return productService.update(id, product);
    }

    public void deleteProduct(int id) throws ProductNotFoundException {
        productService.delete(id);
    }

    // Filter methods
    public List<Product> getAllProductsByAvailability(boolean isAvailable) {
        return productService.getAllProductsByAvailability(isAvailable);
    }

    public List<Product> getProductsByCategory(String category) {
        return productService.getProductsByCategory(category);
    }

    public List<Product> getProductsByPriceGreaterThan(int price) {
        return productService.getProductsByPriceGreaterThan(price);
    }

    public List<Product> getProductsManufacturedAfter(int year) {
        return productService.getProductsManufacturedAfter(year);
    }

    public List<Product> getAvailableProductsWithPriceGreaterThan(double price) {
        return productService.getAvailableProductsWithPriceGreaterThan(price);
    }

    // Product details methods
    public List<String> getAllProductsName() {
        return productService.getAllProductsName();
    }

    public List<String> getDistinctCategories() {
        return productService.getDistinctCategories();
    }

    public long getTotalProductsCount() {
        return productService.getTotalProductsCount();
    }

    public boolean existsProductsByCompany(String company) {
        return productService.existsProductsByCompany(company);
    }

    public boolean areAllProductsAvailable() {
        return productService.areAllProductsAvailable();
    }

    // Sorting methods
    public List<Product> getProductsSortedByPriceAsc() {
        return productService.getProductsSortedByPriceAsc();
    }

    public List<Product> getProductsSortedByNameDesc() {
        return productService.getProductsSortedByNameDesc();
    }

    public List<Product> getTopNMostExpensiveProducts(int limit) {
        return productService.getTopNMostExpensiveProducts(limit);
    }

    public Map<String, List<Product>> getTopThreeMostExpensiveProductsByCategory() {
        return productService.getTopThreeMostExpensiveProductsByCategory();
    }

    // Price calculation methods
    public double calculateTotalInventoryValue() {
        return productService.calculateTotalInventoryValue();
    }

    public BigDecimal calculateFinalPrice(Product product) {
        return productService.calculateFinalPrice(product);
    }

    public BigDecimal calculateTotalFinalPrice(List<Product> products) {
        return productService.calculateTotalFinalPrice(products);
    }

    public Map<String, BigDecimal> getAveragePriceByCategory() {
        return productService.getAveragePriceByCategory();
    }

    // Grouping methods
    public Map<String, Long> getProductsCountFromCategory() {
        return productService.getProductsCountFromCategory();
    }

    public Map<String, List<Product>> getProductsGroupedByCategory() {
        return productService.getProductsGroupedByCategory();
    }

    public Map<String, List<Product>> getProductsGroupedByCompany() {
        return productService.getProductsGroupedByCompany();
    }

    // Partition methods
    public Map<Boolean, List<Product>> getProductsPartitionedByAvailability() {
        return productService.getProductsPartitionedByAvailability();
    }

    // Min and max price methods
    public Optional<Product> getProductWithHighestPrice() {
        return productService.getProductWithHighestPrice();
    }

    public List<Product> getProductsWithHighestPrice() {
        return productService.getProductsWithHighestPrice();
    }

    public Optional<Product> getProductWithLowestPrice() {
        return productService.getProductWithLowestPrice();
    }

    public List<Product> getProductsWithLowestPrice() {
        return productService.getProductsWithLowestPrice();
    }

    // Optional and map lookup methods
    public Optional<Product> getFirstProduct() {
        return productService.getFirstProduct();
    }

    public Optional<Product> getProductByIdOptional(int id) {
        return productService.getProductById(id);
    }

    public Map<Integer, Product> getProductMapById() {
        return productService.getProductMapById();
    }

}
