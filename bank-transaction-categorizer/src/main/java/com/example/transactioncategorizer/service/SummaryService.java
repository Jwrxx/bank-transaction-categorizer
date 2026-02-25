package com.example.transactioncategorizer.service;

import com.example.transactioncategorizer.dto.summary.CategorySummaryResponse;
import com.example.transactioncategorizer.entity.Transaction;
import com.example.transactioncategorizer.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class SummaryService {
    private final TransactionRepository transactionRepository;

    public SummaryService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public List<CategorySummaryResponse> summaryForMonth(YearMonth month) {
        List<Transaction> inMonth = transactionRepository.findAll().stream()
                .filter(t -> t.getDate() != null && YearMonth.from(t.getDate()).equals(month))
                .toList();

        Map<String, List<Transaction>> grouped = inMonth.stream()
                .collect(Collectors.groupingBy(t -> t.getCategory() == null ? "UNCATEGORIZED" : t.getCategory()));

        List<CategorySummaryResponse> result = new ArrayList<>();

        for (var entry : grouped.entrySet()) {
            String category = entry.getKey();
            List<Transaction> txs = entry.getValue();

            BigDecimal total = txs.stream()
                    .map(Transaction::getAmount)
                    .filter(Objects::nonNull)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            long count = txs.size();

            result.add(new CategorySummaryResponse(category, total, count));
        }

        // Sort by totalAmount descending (nice for demo)
        result.sort((a, b) -> b.getTotalAmount().compareTo(a.getTotalAmount()));
        return result;
    }
}
