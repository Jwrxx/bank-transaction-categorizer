package com.example.transactioncategorizer.config;

import com.example.transactioncategorizer.entity.CategoryRule;
import com.example.transactioncategorizer.entity.Transaction;
import com.example.transactioncategorizer.repository.CategoryRuleRepository;
import com.example.transactioncategorizer.repository.TransactionRepository;
import com.example.transactioncategorizer.service.CategorizationService;
import com.example.transactioncategorizer.service.model.CategorizationResult;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;


@Component
public class DemoDataSeeder implements CommandLineRunner {

    private final CategoryRuleRepository ruleRepository;
    private final TransactionRepository transactionRepository;
    private final CategorizationService categorizationService;

    public DemoDataSeeder(CategoryRuleRepository ruleRepository,
                          TransactionRepository transactionRepository,
                          CategorizationService categorizationService) {
        this.ruleRepository = ruleRepository;
        this.transactionRepository = transactionRepository;
        this.categorizationService = categorizationService;
    }

    @Override
    public void run(String... args) {
        if (ruleRepository.count() == 0) {
            ruleRepository.saveAll(List.of(
                    rule("starbucks", "FOOD", 10),
                    rule("shell", "GAS", 8),
                    rule("uber", "TRANSPORT", 7),
                    rule("netflix", "BILLS", 6),
                    rule("amazon", "SHOPPING", 5),
                    rule("paycheck", "INCOME", 9),
                    rule("rent", "HOUSING", 20),
                    rule("publix", "GROCERIES", 9),
                    rule("gym", "FITNESS", 7),
                    rule("apple", "BILLS", 6)
            ));
        }

        // Seed transactions only if empty
        if (transactionRepository.count() > 0) {
            return;
        }

        // 2025-11
        seedTx("Paycheck", "Direct deposit", new BigDecimal("1500.00"), LocalDate.of(2025, 11, 15));
        seedTx("Publix", "Groceries", new BigDecimal("-74.22"), LocalDate.of(2025, 11, 16));
        seedTx("Shell", "Gas", new BigDecimal("-42.10"), LocalDate.of(2025, 11, 18));
        seedTx("Netflix", "Monthly subscription", new BigDecimal("-15.49"), LocalDate.of(2025, 11, 20));

        // 2025-12
        seedTx("Rent", "Apartment rent", new BigDecimal("-1250.00"), LocalDate.of(2025, 12, 1));
        seedTx("Starbucks", "Latte", new BigDecimal("-6.25"), LocalDate.of(2025, 12, 3));
        seedTx("Uber", "Ride", new BigDecimal("-18.50"), LocalDate.of(2025, 12, 5));
        seedTx("Amazon", "Household items", new BigDecimal("-32.99"), LocalDate.of(2025, 12, 8));

        // 2026-01
        seedTx("Paycheck", "Direct deposit", new BigDecimal("1500.00"), LocalDate.of(2026, 1, 5));
        seedTx("Gym", "Monthly membership", new BigDecimal("-29.99"), LocalDate.of(2026, 1, 6));
        seedTx("Publix", "Groceries", new BigDecimal("-62.14"), LocalDate.of(2026, 1, 9));
        seedTx("Shell", "Gas + snacks", new BigDecimal("-28.30"), LocalDate.of(2026, 1, 12));
        seedTx("Apple", "iCloud storage", new BigDecimal("-2.99"), LocalDate.of(2026, 1, 13));

        // 2026-02
        seedTx("Starbucks", "Iced coffee", new BigDecimal("-6.75"), LocalDate.of(2026, 2, 2));
        seedTx("Uber", "Ride downtown", new BigDecimal("-14.10"), LocalDate.of(2026, 2, 4));
        seedTx("Amazon", "Gym accessories", new BigDecimal("-24.19"), LocalDate.of(2026, 2, 7));
        seedTx("Netflix", "Monthly subscription", new BigDecimal("-15.49"), LocalDate.of(2026, 2, 10));
        seedTx("Paycheck", "Direct deposit", new BigDecimal("1500.00"), LocalDate.of(2026, 2, 15));
    }

    private CategoryRule rule(String keyword, String category, int priority) {
        CategoryRule r = new CategoryRule();
        r.setKeyword(keyword);
        r.setCategory(category);
        r.setPriority(priority);
        return r;
    }

    private void seedTx(String merchant, String description, BigDecimal amount, LocalDate date) {
        Transaction tx = new Transaction();
        tx.setMerchant(merchant);
        tx.setDescription(description);
        tx.setAmount(amount);
        tx.setDate(date);

        CategorizationResult result = categorizationService.categorize(merchant, description);
        tx.setCategory(result.getCategory());
        tx.setConfidence(result.getConfidence());

        transactionRepository.save(tx);
    }
}
