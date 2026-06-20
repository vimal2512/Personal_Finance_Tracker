package com.persoanal_finance.controller;

import com.persoanal_finance.entity.Transaction;
import com.persoanal_finance.entity.User;
import com.persoanal_finance.repository.UserRepository;
import com.persoanal_finance.services.TransactionServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api")
public class FinanceController {

    @Autowired
    private TransactionServices transactionServices;

    @Autowired
    private UserRepository userRepository;

    // POST: Add a new transaction and update balance
    @PostMapping("/transactions")
    public ResponseEntity<Transaction> addTransaction(
            @Valid
            @RequestBody Transaction transaction,
            @RequestParam String email
    ) {
        // Find user by email
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Set user in transaction
        transaction.setUser(user);

        // Update user's balance based on the transaction type
        if ("expense".equalsIgnoreCase(transaction.getType())) {
            user.setBalance(user.getBalance() - transaction.getAmount());
        } else if ("income".equalsIgnoreCase(transaction.getType())) {
            user.setBalance(user.getBalance() + transaction.getAmount());
        }

        // Save user balance update
        userRepository.save(user);

        // Save transaction to the database
        Transaction savedTransaction = transactionServices.addTransaction(transaction);

        // Return the saved transaction as the response
        return ResponseEntity.ok(savedTransaction);
    }

    // GET: Fetch transactions by email
    @GetMapping("/transactions")
    public ResponseEntity<?> getUserTransactions(@RequestParam String email) {
        List<Transaction> transactions = transactionServices.getTransactionsByEmail(email);
        if (transactions.isEmpty()) {
            return ResponseEntity.ok(Collections.singletonMap("message", "No transactions found. Start by adding your first one!"));
        }
        return ResponseEntity.ok(transactions);
    }
}
