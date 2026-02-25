package com.example.transactioncategorizer.repository;

import com.example.transactioncategorizer.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}
