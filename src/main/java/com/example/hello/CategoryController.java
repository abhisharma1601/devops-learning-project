package com.example.hello;

import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CategoryController {

    @GetMapping(value = "/categories", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Category> categories() {
        return List.of(
                new Category(1, "Stationery"),
                new Category(2, "Books"),
                new Category(3, "Electronics")
        );
    }

    public record Category(int id, String name) {
    }
}
