package com.rvg.ReactiveProgramming.controller;

import com.rvg.ReactiveProgramming.model.Customer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Unit tests for DataController focusing on Customer-related endpoints.
 */
@ExtendWith(MockitoExtension.class)
class DataControllerCustomerTest {

    @Mock
    private ReactiveMongoTemplate reactiveMongoTemplate;

    @InjectMocks
    private DataController dataController;

    private Customer customer;

    @BeforeEach
    void setUp() {
        customer = new Customer("John Doe", "Software Engineer");
    }

    @Test
    void testCreateCustomer_Success() {
        when(reactiveMongoTemplate.save(any(Customer.class))).thenReturn(Mono.just(customer));

        Mono<ResponseEntity<Customer>> result = dataController.createCustomer(customer);

        StepVerifier.create(result)
                .expectNextMatches(response ->
                        response.getStatusCode() == HttpStatus.OK &&
                                response.getBody() != null &&
                                response.getBody().getName().equals("John Doe") &&
                                response.getBody().getJob().equals("Software Engineer")
                )
                .verifyComplete();

        verify(reactiveMongoTemplate, times(1)).save(any(Customer.class));
    }

    @Test
    void testCreateCustomer_Error() {
        when(reactiveMongoTemplate.save(any(Customer.class)))
                .thenReturn(Mono.error(new RuntimeException("Database error")));

        Mono<ResponseEntity<Customer>> result = dataController.createCustomer(customer);

        StepVerifier.create(result)
                .expectNextMatches(response ->
                        response.getStatusCode() == HttpStatus.INTERNAL_SERVER_ERROR &&
                                response.getBody() == null
                )
                .verifyComplete();

        verify(reactiveMongoTemplate, times(1)).save(any(Customer.class));
    }

    @Test
    void testCreateCustomer_DuplicateKeyException() {
        when(reactiveMongoTemplate.save(any(Customer.class)))
                .thenReturn(Mono.error(new DuplicateKeyException("Duplicate ID")));

        Mono<ResponseEntity<Customer>> result = dataController.createCustomer(customer);

        StepVerifier.create(result)
                .expectNextMatches(response ->
                        response.getStatusCode() == HttpStatus.INTERNAL_SERVER_ERROR
                )
                .verifyComplete();
    }

    @Test
    void testFindCustomerById_Success() {
        String customerId = "customer-123";
        when(reactiveMongoTemplate.findOne(any(Query.class), eq(Customer.class)))
                .thenReturn(Mono.just(customer));

        Mono<Customer> result = dataController.findCustomerById(customerId);

        StepVerifier.create(result)
                .expectNextMatches(c ->
                        c.getName().equals("John Doe") &&
                                c.getJob().equals("Software Engineer")
                )
                .verifyComplete();

        verify(reactiveMongoTemplate, times(1)).findOne(any(Query.class), eq(Customer.class));
    }

    @Test
    void testFindCustomerById_NotFound() {
        String customerId = "non-existent-id";
        when(reactiveMongoTemplate.findOne(any(Query.class), eq(Customer.class)))
                .thenReturn(Mono.empty());

        Mono<Customer> result = dataController.findCustomerById(customerId);

        StepVerifier.create(result)
                .verifyComplete();

        verify(reactiveMongoTemplate, times(1)).findOne(any(Query.class), eq(Customer.class));
    }

    @Test
    void testFindCustomerById_Error() {
        String customerId = "customer-123";
        when(reactiveMongoTemplate.findOne(any(Query.class), eq(Customer.class)))
                .thenReturn(Mono.error(new RuntimeException("Database connection error")));

        Mono<Customer> result = dataController.findCustomerById(customerId);

        StepVerifier.create(result)
                .expectError(RuntimeException.class)
                .verify();

        verify(reactiveMongoTemplate, times(1)).findOne(any(Query.class), eq(Customer.class));
    }

    @Test
    void testGetCustomerById_Success() {
        String customerId = "customer-123";
        when(reactiveMongoTemplate.findOne(any(Query.class), eq(Customer.class)))
                .thenReturn(Mono.just(customer));

        Mono<Customer> result = dataController.getCustomerById(customerId);

        StepVerifier.create(result)
                .expectNext(customer)
                .verifyComplete();
    }
}