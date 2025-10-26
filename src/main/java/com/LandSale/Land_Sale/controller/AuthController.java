package com.LandSale.Land_Sale.controller;

import com.LandSale.Land_Sale.entity.User;
import com.LandSale.Land_Sale.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
        try {
            String email = credentials.get("email");
            String password = credentials.get("password");

            User user = userService.authenticateUser(email, password);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("user", user);
            response.put("message", "Login successful");

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);

            // Better error messages
            String errorMessage = e.getMessage();
            if (errorMessage.contains("Invalid email") || errorMessage.contains("password")) {
                response.put("message", "Incorrect email or password. Please try again.");
            } else if (errorMessage.contains("deactivated")) {
                response.put("message", "Your account has been deactivated. Please contact support.");
            } else {
                response.put("message", "Login failed. Please check your credentials.");
            }

            return ResponseEntity.badRequest().body(response);
        }
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Logged out successfully");
        return ResponseEntity.ok(response);
    }
}