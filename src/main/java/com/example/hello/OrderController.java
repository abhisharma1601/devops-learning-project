package com.example.hello;

import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    @GetMapping(value = "/orders", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Order> orders() {
        return List.of(
                new Order(1, "Notebook", 2),
                new Order(2, "Pencil", 3)
        );
    }

    public record Order(int id, String product, int quantity) {
    }
}
