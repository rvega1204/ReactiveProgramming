package com.rvg.ReactiveProgramming.tutorials;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;

/*
    Backpressure Strategies in Reactive Programming

    This tutorial demonstrates different backpressure strategies using Project Reactor.
    Backpressure is a mechanism to handle situations where the data producer is faster
    than the data consumer. The following strategies are illustrated:

    1. No Overflow: A controlled data stream that does not overwhelm the consumer.
    2. Overflow: A fast data stream that can overwhelm the consumer, leading to potential issues.
    3. Drop on Backpressure: Drops items when the consumer is overwhelmed.
    4. Buffer on Backpressure: Buffers items when the consumer is overwhelmed.
 */
public class BackPressureTutorial {

    private Flux<Long> createNoOverflowFlux() {
        return Flux.range(1, Integer.MAX_VALUE)
                .log()
                .concatMap(x -> Mono.delay(Duration.ofMillis(100)));
    }

    private Flux<Long> createOverflowFlux() {
        return Flux.interval(Duration.ofMillis(1))
                .log()
                .concatMap(x -> Mono.delay(Duration.ofMillis(100)));
    }

    private Flux<Long> createDropOnBackpressureFlux() {
        return Flux.interval(Duration.ofMillis(1))
                .onBackpressureDrop()
                .log()
                .concatMap(x -> Mono.delay(Duration.ofMillis(100)).thenReturn(x))
                .doOnNext(a -> System.out.println("Processed: " + a));
    }

    private Flux<Long> createBufferOnBackpressureFlux() {
        return Flux.interval(Duration.ofMillis(1))
                .onBackpressureBuffer(50)
                .concatMap(x -> Mono.delay(Duration.ofMillis(100)).thenReturn(x))
                .doOnNext(a -> System.out.println("Processed: " + a));
    }

    public static void main(String[] args) {
        BackPressureTutorial tutorial = new BackPressureTutorial();
        tutorial.createNoOverflowFlux()
                .blockLast();

        tutorial.createOverflowFlux()
                .blockLast();

        tutorial.createDropOnBackpressureFlux()
                .blockLast();

        tutorial.createBufferOnBackpressureFlux()
                .blockLast();
    }
}
