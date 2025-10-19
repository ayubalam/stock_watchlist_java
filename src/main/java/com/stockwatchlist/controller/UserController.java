package com.stockwatchlist.controller;

import com.stockwatchlist.model.User;
import com.stockwatchlist.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*; // Using wildcard for simplicity

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    // Existing POST: Create User
    @PostMapping
    public ResponseEntity<User> addUser(@RequestBody User user) {
        User newUser = userService.registerUser(user);
        return new ResponseEntity<>(newUser, HttpStatus.CREATED);
    }

    // NEW PUT: Update User Details
    @PutMapping("/{id}") // Maps to PUT /api/users/{id}
    public ResponseEntity<User> updateUser(@PathVariable(value = "id") Long userId,
                                           @RequestBody User userDetails) {

        User updatedUser = userService.updateUser(userId, userDetails);

        if (updatedUser != null) {
            return ResponseEntity.ok(updatedUser); // Returns 200 OK
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); // Returns 404 Not Found
        }
    }
}