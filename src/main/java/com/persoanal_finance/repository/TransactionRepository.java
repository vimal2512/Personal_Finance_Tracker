package com.persoanal_finance.repository;
import com.persoanal_finance.entity.Transaction;

import com.persoanal_finance.entity.User;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

@Repository
public interface TransactionRepository  extends JpaRepository<Transaction, Long> {
    List<Transaction> findByUserEmail(String email);
    List<Transaction> findByUser(User user);

}
