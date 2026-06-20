package com.persoanal_finance.services;

import com.persoanal_finance.entity.Transaction;
import com.persoanal_finance.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Service
public class TransactionServices {

    @Autowired
    private TransactionRepository transactionRepository;

    public Transaction addTransaction(Transaction transaction) {
        return transactionRepository.save(transaction);
    }

    // Removed generic getAll() as it's not needed for user-specific logic

    public List<Transaction> getTransactionsByEmail(String email) {
        return transactionRepository.findByUserEmail(email); // custom JPA method
    }
}
