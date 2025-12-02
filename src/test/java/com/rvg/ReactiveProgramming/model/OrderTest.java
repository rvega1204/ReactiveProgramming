package com.rvg.ReactiveProgramming.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

/*
 * Unit tests for the Order class.
 */
class OrderTest {

    private Order order;
    private static final String CUSTOMER_ID = "customer-123";
    private static final Double TOTAL = 100.0;
    private static final Double DISCOUNT = 10.0;

    @BeforeEach
    void setUp() {
        order = new Order(CUSTOMER_ID, TOTAL, DISCOUNT);
    }

    @Test
    @DisplayName("Should create order with valid data")
    void testOrderCreation() {
        assertNotNull(order);
        assertNotNull(order.getId());
        assertEquals(CUSTOMER_ID, order.getCustomerId());
        assertEquals(TOTAL, order.getTotal());
        assertEquals(DISCOUNT, order.getDiscount());
    }

    @Test
    @DisplayName("Should generate unique ID for each order")
    void testUniqueIdGeneration() {
        Order order1 = new Order(CUSTOMER_ID, TOTAL, DISCOUNT);
        Order order2 = new Order(CUSTOMER_ID, TOTAL, DISCOUNT);

        assertNotNull(order1.getId());
        assertNotNull(order2.getId());
        assertNotEquals(order1.getId(), order2.getId());
    }

    @Test
    @DisplayName("Should set and get customer ID")
    void testCustomerIdSetterAndGetter() {
        String newCustomerId = "customer-456";
        order.setCustomerId(newCustomerId);

        assertEquals(newCustomerId, order.getCustomerId());
    }

    @Test
    @DisplayName("Should set and get total")
    void testTotalSetterAndGetter() {
        Double newTotal = 200.0;
        order.setTotal(newTotal);

        assertEquals(newTotal, order.getTotal());
    }

    @Test
    @DisplayName("Should set and get discount")
    void testDiscountSetterAndGetter() {
        Double newDiscount = 20.0;
        order.setDiscount(newDiscount);

        assertEquals(newDiscount, order.getDiscount());
    }

    @Test
    @DisplayName("Should handle null values")
    void testNullValues() {
        order.setCustomerId(null);
        order.setTotal(null);
        order.setDiscount(null);

        assertNull(order.getCustomerId());
        assertNull(order.getTotal());
        assertNull(order.getDiscount());
    }

    @Test
    @DisplayName("Should handle zero and negative values")
    void testZeroAndNegativeValues() {
        order.setTotal(0.0);
        order.setDiscount(-5.0);

        assertEquals(0.0, order.getTotal());
        assertEquals(-5.0, order.getDiscount());
    }

    @Test
    @DisplayName("Should return correct string representation")
    void testToString() {
        String orderString = order.toString();

        assertNotNull(orderString);
        assertTrue(orderString.contains("Order{"));
        assertTrue(orderString.contains("id="));
        assertTrue(orderString.contains("customerId='" + CUSTOMER_ID));
        assertTrue(orderString.contains("total=" + TOTAL));
        assertTrue(orderString.contains("discount=" + DISCOUNT));
    }

    @Test
    @DisplayName("Should maintain immutable ID after creation")
    void testIdImmutability() {
        String originalId = order.getId();

        // Attempt to modify other fields
        order.setCustomerId("new-customer");
        order.setTotal(500.0);
        order.setDiscount(50.0);

        // ID should remain unchanged
        assertEquals(originalId, order.getId());
    }

    @Test
    @DisplayName("Should handle large decimal values")
    void testLargeDecimalValues() {
        Double largeTotal = 999999.99;
        Double largeDiscount = 99999.99;

        order.setTotal(largeTotal);
        order.setDiscount(largeDiscount);

        assertEquals(largeTotal, order.getTotal());
        assertEquals(largeDiscount, order.getDiscount());
    }
}