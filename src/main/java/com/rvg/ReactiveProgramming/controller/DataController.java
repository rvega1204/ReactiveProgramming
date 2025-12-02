package com.rvg.ReactiveProgramming.controller;

import com.rvg.ReactiveProgramming.model.Customer;
import com.rvg.ReactiveProgramming.model.Order;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import reactor.util.function.Tuple2;

import java.util.Map;

/**
 * DataController handles REST endpoints for creating and retrieving customers and orders,
 * as well as calculating sales summaries.
 */
@RestController
public class DataController {

    private static final Logger log = LoggerFactory.getLogger(DataController.class);

    @Autowired
    private ReactiveMongoTemplate reactiveMongoTemplate;

    /**
     * Creates a new customer.
     *
     * @param customer the customer to create
     * @return a Mono emitting the created customer wrapped in a ResponseEntity
     */
    @PostMapping("/customer/create")
    public Mono<ResponseEntity<Customer>> createCustomer(@RequestBody Customer customer) {
        return reactiveMongoTemplate.save(customer)
                .map(ResponseEntity::ok)
                .onErrorResume(error -> {
                    log.error("Error creating customer", error);
                    return Mono.just(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build());
                });
    }

    /**
     * Finds a customer by ID.
     *
     * @param customerId the ID of the customer to find
     * @return a Mono emitting the found customer
     */
    @GetMapping("/customer/find-by-id")
    public Mono<Customer> findCustomerById(@RequestParam("customerId") String customerId) {
        return getCustomerById(customerId);
    }

    /**
     * Creates a new order.
     *
     * @param order the order to create
     * @return a Mono emitting the created order wrapped in a ResponseEntity
     */
    @PostMapping("/order/create")
    public Mono<ResponseEntity<Order>> createOrder(@RequestBody Order order) {
        return reactiveMongoTemplate.save(order)
                .map(ResponseEntity::ok)
                .onErrorResume(error -> {
                    log.error("Error creating order", error);
                    return Mono.just(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build());
                });
    }

    /**
     * Calculates the sales summary for all customers.
     *
     * @return a Mono emitting a ResponseEntity containing a map of customer names to their total sales
     */
    @GetMapping("/sales/summary")
    public Mono<ResponseEntity<Map<String, Double>>> calculateSalesSummary() {
        return reactiveMongoTemplate.findAll(Customer.class)
                .flatMap(customer -> Mono.zip(Mono.just(customer), calculateOrderSum(customer.getId())))
                .collectMap(tuple2 -> tuple2.getT1().getName(), Tuple2::getT2)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.ok(Map.of()))
                .onErrorResume(error -> {
                    log.error("Error calculating sales summary", error);
                    return Mono.just(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build());
                });
    }

    /**
     * Calculates the total order sum for a given customer ID.
     *
     * @param customerId the ID of the customer
     * @return a Mono emitting the total order sum
     */
    private Mono<Double> calculateOrderSum(String customerId) {
        Criteria criteria = Criteria.where("customerId").is(customerId);
        Query query = new Query(criteria);
        return reactiveMongoTemplate.find(query, Order.class)
                .map(Order::getTotal)
                .reduce(0.0, Double::sum);
    }

    /**
     * Retrieves a customer by ID.
     *
     * @param customerId the ID of the customer
     * @return a Mono emitting the found customer
     */
    public Mono<Customer> getCustomerById(String customerId) {
        Criteria criteria = Criteria.where("id").is(customerId);
        Query query = new Query(criteria);
        return reactiveMongoTemplate.findOne(query, Customer.class);
    }
}
