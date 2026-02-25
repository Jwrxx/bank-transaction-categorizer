package com.example.transactioncategorizer.service;

import com.example.transactioncategorizer.entity.Transaction;
import com.example.transactioncategorizer.repository.TransactionRepository;
import com.example.transactioncategorizer.service.model.CategorizationResult;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;


@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final CategorizationService categorizationService;

    public TransactionService(TransactionRepository transactionRepository,
                              CategorizationService categorizationService) {
        this.transactionRepository = transactionRepository;
        this.categorizationService = categorizationService;
    }

    public Transaction create(Transaction tx) {
        CategorizationResult result =
                categorizationService.categorize(tx.getMerchant(), tx.getDescription());

        tx.setCategory(result.getCategory());
        tx.setConfidence(result.getConfidence());

        return transactionRepository.save(tx);
    }

    public List<Transaction> listFiltered(String category, LocalDate startDate, LocalDate endDate) {
        return transactionRepository.findAll().stream()
                .filter(tx -> {
                    if (category == null || category.isBlank()) return true;
                    return tx.getCategory() != null &&
                            tx.getCategory().equalsIgnoreCase(category.trim());
                })
                .filter(tx -> {
                    if (startDate == null) return true;
                    return tx.getDate() != null && !tx.getDate().isBefore(startDate);
                })
                .filter(tx -> {
                    if (endDate == null) return true;
                    return tx.getDate() != null && !tx.getDate().isAfter(endDate);
                })
                .toList();
    }

}
