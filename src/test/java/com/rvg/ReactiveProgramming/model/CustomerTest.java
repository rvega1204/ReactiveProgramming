package com.rvg.ReactiveProgramming.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for the Customer model.
 */
class CustomerTest {

    private Customer customer;
    private static final String NAME = "John Doe";
    private static final String JOB = "Software Engineer";

    @BeforeEach
    void setUp() {
        customer = new Customer(NAME, JOB);
    }

    @Test
    @DisplayName("Should create customer with valid data")
    void testCustomerCreation() {
        assertNotNull(customer);
        assertNotNull(customer.getId());
        assertEquals(NAME, customer.getName());
        assertEquals(JOB, customer.getJob());
    }

    @Test
    @DisplayName("Should generate unique ID for each customer")
    void testUniqueIdGeneration() {
        Customer customer1 = new Customer(NAME, JOB);
        Customer customer2 = new Customer(NAME, JOB);

        assertNotNull(customer1.getId());
        assertNotNull(customer2.getId());
        assertNotEquals(customer1.getId(), customer2.getId());
    }

    @Test
    @DisplayName("Should set and get name")
    void testNameSetterAndGetter() {
        String newName = "Jane Smith";
        customer.setName(newName);

        assertEquals(newName, customer.getName());
    }

    @Test
    @DisplayName("Should set and get job")
    void testJobSetterAndGetter() {
        String newJob = "Product Manager";
        customer.setJob(newJob);

        assertEquals(newJob, customer.getJob());
    }

    @Test
    @DisplayName("Should handle null values")
    void testNullValues() {
        customer.setName(null);
        customer.setJob(null);

        assertNull(customer.getName());
        assertNull(customer.getJob());
    }

    @Test
    @DisplayName("Should handle empty strings")
    void testEmptyStrings() {
        customer.setName("");
        customer.setJob("");

        assertEquals("", customer.getName());
        assertEquals("", customer.getJob());
    }

    @Test
    @DisplayName("Should return correct string representation")
    void testToString() {
        String customerString = customer.toString();

        assertNotNull(customerString);
        assertTrue(customerString.contains("Customer{"));
        assertTrue(customerString.contains("id="));
        assertTrue(customerString.contains("name='" + NAME));
        assertTrue(customerString.contains("job='" + JOB));
    }

    @Test
    @DisplayName("Should maintain immutable ID after creation")
    void testIdImmutability() {
        String originalId = customer.getId();

        customer.setName("New Name");
        customer.setJob("New Job");

        assertEquals(originalId, customer.getId());
    }

    @Test
    @DisplayName("Should handle special characters in name and job")
    void testSpecialCharacters() {
        String specialName = "José María O'Brien";
        String specialJob = "Engineer & Designer";

        customer.setName(specialName);
        customer.setJob(specialJob);

        assertEquals(specialName, customer.getName());
        assertEquals(specialJob, customer.getJob());
    }

    @Test
    @DisplayName("Should handle long strings")
    void testLongStrings() {
        String longName = "A".repeat(1000);
        String longJob = "B".repeat(1000);

        customer.setName(longName);
        customer.setJob(longJob);

        assertEquals(longName, customer.getName());
        assertEquals(longJob, customer.getJob());
        assertEquals(1000, customer.getName().length());
        assertEquals(1000, customer.getJob().length());
    }

    @Test
    @DisplayName("Should create customer with null values in constructor")
    void testConstructorWithNullValues() {
        Customer nullCustomer = new Customer(null, null);

        assertNotNull(nullCustomer);
        assertNotNull(nullCustomer.getId());
        assertNull(nullCustomer.getName());
        assertNull(nullCustomer.getJob());
    }
}