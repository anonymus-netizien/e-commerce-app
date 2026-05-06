package com.company.ecommerce.repository;

import com.company.ecommerce.enums.Gender;
import com.company.ecommerce.model.Address;
import com.company.ecommerce.model.Customer;
import com.company.ecommerce.util.CsvParser;
import junit.framework.TestCase;

public class CustomerRepositoryTest extends TestCase {

    public void testSaveAddsCustomerLoadedFromCsv() throws Exception {
        CustomerRepository repository = new CustomerRepository(new CsvParser());
        int initialSize = repository.findAll().size();

        Address address = Address.builder()
                .houseNo("10")
                .street("Test Street")
                .area("Test Area")
                .city("Test City")
                .pincode(500001)
                .build();

        Customer customer = Customer.builder()
                .id(99999)
                .name("Signup Test")
                .email("signup.test@example.com")
                .phoneNo("9999999999")
                .password("Password@123")
                .age((byte) 25)
                .gender(Gender.OTHER)
                .residentialAddress(address)
                .shippingAddress(address)
                .build();

        repository.save(customer);

        assertEquals(initialSize + 1, repository.findAll().size());
        assertTrue(repository.exists("signup.test@example.com"));
    }
}
