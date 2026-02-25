package com.example.transactioncategorizer.repository;

import com.example.transactioncategorizer.entity.CategoryRule;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRuleRepository extends JpaRepository<CategoryRule, Long> {
}
