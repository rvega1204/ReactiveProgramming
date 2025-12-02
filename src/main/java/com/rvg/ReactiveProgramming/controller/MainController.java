package com.rvg.ReactiveProgramming.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import reactor.core.publisher.Mono;

/**
 * MainController handles the root endpoint of the application.
 */
@Controller
public class MainController {

    @GetMapping("/")
    public Mono<String> handleMain() {
        return Mono.just("home");
    }
}
