package com.example.hello;

import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    @GetMapping(value = "/products", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<String> products() {
        return List.of("Notebook", "Pencil", "Eraser");
    }
}
