package com.example.hello;

import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    private static final List<User> USERS = List.of(
            new User(1, "Alice"),
            new User(2, "Bob"),
            new User(3, "Charlie"),
            new User(3, "Charlie1")
    );

    @GetMapping(value = "/users", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<User> users() {
        return USERS;
    }

    public record User(int id, String name) {
    }
}
