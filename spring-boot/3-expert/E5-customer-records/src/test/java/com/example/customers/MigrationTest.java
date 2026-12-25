package com.example.customers;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class MigrationTest {

    @Autowired
    private CustomerRepository customers;

    @Test
    void migrationsRunAndSchemaIsValid() {
        Customer customer = customers.save(new Customer("Alice Martin", "alice@example.com"));

        assertThat(customers.findById(customer.getId())).isPresent();
    }
}
