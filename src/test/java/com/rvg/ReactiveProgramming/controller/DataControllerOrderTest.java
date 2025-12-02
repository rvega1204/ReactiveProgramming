package com.rvg.ReactiveProgramming.controller;

import com.rvg.ReactiveProgramming.model.Order;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for DataController focusing on Order-related endpoints.
 */
@ExtendWith(MockitoExtension.class)
class DataControllerOrderTest {

    @Mock
    private ReactiveMongoTemplate reactiveMongoTemplate;

    @InjectMocks
    private DataController dataController;

    private Order order;

    @BeforeEach
    void setUp() {
        order = new Order("customer-123", 100.0, 10.0);
    }

    @Test
    void testCreateOrder_Success() {
        when(reactiveMongoTemplate.save(any(Order.class))).thenReturn(Mono.just(order));

        Mono<ResponseEntity<Order>> result = dataController.createOrder(order);

        StepVerifier.create(result)
                .expectNextMatches(response ->
                        response.getStatusCode() == HttpStatus.OK &&
                                response.getBody() != null &&
                                response.getBody().getCustomerId().equals("customer-123")
                )
                .verifyComplete();

        verify(reactiveMongoTemplate, times(1)).save(any(Order.class));
    }

    @Test
    void testCreateOrder_Error() {
        when(reactiveMongoTemplate.save(any(Order.class)))
                .thenReturn(Mono.error(new RuntimeException("Database error")));

        Mono<ResponseEntity<Order>> result = dataController.createOrder(order);

        StepVerifier.create(result)
                .expectNextMatches(response ->
                        response.getStatusCode() == HttpStatus.INTERNAL_SERVER_ERROR
                )
                .verifyComplete();

        verify(reactiveMongoTemplate, times(1)).save(any(Order.class));
    }

    @Test
    void testCreateOrder_EmptyResponse() {
        when(reactiveMongoTemplate.save(any(Order.class))).thenReturn(Mono.empty());

        Mono<ResponseEntity<Order>> result = dataController.createOrder(order);

        StepVerifier.create(result)
                .verifyComplete();

        verify(reactiveMongoTemplate, times(1)).save(any(Order.class));
    }

    @Test
    void testCreateOrder_DuplicateKeyException() {
        when(reactiveMongoTemplate.save(any(Order.class)))
                .thenReturn(Mono.error(new org.springframework.dao.DuplicateKeyException("Duplicate ID")));

        Mono<ResponseEntity<Order>> result = dataController.createOrder(order);

        StepVerifier.create(result)
                .expectNextMatches(response ->
                        response.getStatusCode() == HttpStatus.INTERNAL_SERVER_ERROR
                )
                .verifyComplete();
    }
}