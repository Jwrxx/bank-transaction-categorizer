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
        if (ruleRepository.count() > 0) return;

        // Rules (at least 6)
        ruleRepository.saveAll(List.of(
                rule("starbucks", "FOOD", 10),
                rule("shell", "GAS", 8),
                rule("uber", "TRANSPORT", 7),
                rule("netflix", "BILLS", 6),
                rule("amazon", "SHOPPING", 5),
                rule("paycheck", "INCOME", 9)
        ));

        // Transactions (at least 10)
        seedTx("Starbucks", "Latte", new BigDecimal("-6.25"), LocalDate.now().minusDays(10));
        seedTx("Shell", "Gas", new BigDecimal("-45.10"), LocalDate.now().minusDays(9));
        seedTx("Uber", "Ride downtown", new BigDecimal("-18.50"), LocalDate.now().minusDays(8));
        seedTx("Netflix", "Monthly subscription", new BigDecimal("-15.49"), LocalDate.now().minusDays(7));
        seedTx("Amazon", "Household items", new BigDecimal("-32.99"), LocalDate.now().minusDays(6));
        seedTx("Paycheck", "Direct deposit", new BigDecimal("1500.00"), LocalDate.now().minusDays(5));
        seedTx("Starbucks", "Breakfast sandwich", new BigDecimal("-9.75"), LocalDate.now().minusDays(4));
        seedTx("Amazon", "Gym accessories", new BigDecimal("-24.19"), LocalDate.now().minusDays(3));
        seedTx("Shell", "Snacks + gas", new BigDecimal("-12.30"), LocalDate.now().minusDays(2));
        seedTx("Uber", "Ride home", new BigDecimal("-14.10"), LocalDate.now().minusDays(1));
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
