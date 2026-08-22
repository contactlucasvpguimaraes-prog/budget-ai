package com.springia.budget_ai.repository;

import com.springia.budget_ai.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}