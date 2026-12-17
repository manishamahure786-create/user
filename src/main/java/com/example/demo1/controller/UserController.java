package com.example.demo1.controller;

import com.example.demo1.model.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;


@RestController
@RequestMapping("/api/users")

public class UserController {
    private final List<User> users = new CopyOnWriteArrayList<>();
    private final AtomicInteger idCounter = new AtomicInteger(2);

    public UserController(){
        users.add(new User(1,"Krishna","Pw123", LocalDate.of
                (1987,5,15),
                "Krisha@gmail.com"));
    }

    @GetMapping
    public List<User>getAllUsers(){
        return users;
    }

    @GetMapping("/{id}")
    public ResponseEntity<User>getUser(@PathVariable int id){
        return users.stream()
                    .filter(user -> user.getId()==id)
                    .findFirst()
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<User>createUser(@RequestBody User user) {
        user.setId(idCounter.getAndIncrement());
        users.add(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }
}

