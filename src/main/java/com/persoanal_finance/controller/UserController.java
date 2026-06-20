package com.persoanal_finance.controller;

import com.persoanal_finance.dto.LoginRequest;
import com.persoanal_finance.entity.Transaction;
import com.persoanal_finance.entity.User;
import com.persoanal_finance.repository.TransactionRepository;
import com.persoanal_finance.repository.UserRepository;
import com.persoanal_finance.services.UserServices;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserServices userServices;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    // Signup
    @PostMapping("/signup")
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User createdUser = userServices.createUser(user);
        return ResponseEntity.ok(createdUser);
    }

    // Login
    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> loginUser(@RequestBody LoginRequest loginRequest) {
        String email = loginRequest.getEmail();
        String password = loginRequest.getPassword();

        User existingUser = userServices.getUserByEmail(email);

        if (existingUser == null) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("message", "User not found");
            return ResponseEntity.status(404).body(errorResponse);
        }

        if (!existingUser.getPassword().equals(password)) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("message", "Invalid password");
            return ResponseEntity.status(401).body(errorResponse);
        }

        Map<String, String> response = new HashMap<>();
        response.put("email", existingUser.getEmail());
        return ResponseEntity.ok(response);
    }

    // Get computed balance
    // Get income, expense and balance summary
    @GetMapping("/users/balance")
    public ResponseEntity<Map<String, Object>> getUserBalance(@RequestParam String email) {
        Optional<User> optionalUser = userRepository.findByEmail(email);

        if (optionalUser.isEmpty()) {
            return ResponseEntity.status(404).body(Map.of("message", "User not found"));
        }

        User user = optionalUser.get();

        List<Transaction> transactions = transactionRepository.findByUser(user);

        double income = transactions.stream()
                .filter(t -> "income".equalsIgnoreCase(t.getType()))
                .mapToDouble(Transaction::getAmount)
                .sum();

        double expense = transactions.stream()
                .filter(t -> "expense".equalsIgnoreCase(t.getType()))
                .mapToDouble(Transaction::getAmount)
                .sum();

        double balance = income - expense;

        Map<String, Object> response = new HashMap<>();
        response.put("income", income);
        response.put("expense", expense);
        response.put("balance", balance);

        return ResponseEntity.ok(response);
    }

}
