package com.expense.tracker.controller;

import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.expense.tracker.entity.User;
import com.expense.tracker.repository.UserRepository;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserRepository repo;

    // =========================
    // REGISTER
    // =========================
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {

        if (user == null ||
            user.getUsername() == null || user.getPassword() == null ||
            user.getUsername().isBlank() || user.getPassword().isBlank()) {

            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of(
                            "success", false,
                            "message", "Invalid input"
                    ));
        }

        Optional<User> existing = repo.findByUsername(user.getUsername());

        if (existing.isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of(
                            "success", false,
                            "message", "Username already exists"
                    ));
        }

        repo.save(user);

        return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Registration successful"
        ));
    }

    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {

        
        if (user == null ||
            user.getUsername() == null || user.getPassword() == null ||
            user.getUsername().isBlank() || user.getPassword().isBlank()) {

            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of(
                            "success", false,
                            "message", "Username or Password missing"
                    ));
        }

        String username = user.getUsername().trim();
        String password = user.getPassword();

        System.out.println("LOGIN USERNAME = " + username);

        Optional<User> dbUser = repo.findByUsername(username);

        if (dbUser.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of(
                            "success", false,
                            "message", "Invalid credentials"
                    ));
        }

        if (!dbUser.get().getPassword().equals(password)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of(
                            "success", false,
                            "message", "Invalid credentials"
                    ));
        }

        return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Login successful",
                "username", username
        ));
    }
}