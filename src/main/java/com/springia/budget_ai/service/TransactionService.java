package com.springia.budget_ai.service;

import com.springia.budget_ai.entity.Transaction;
import com.springia.budget_ai.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository repository;

    public TransactionService(TransactionRepository repository) {
        this.repository = repository;
    }

    public Transaction salvar(Transaction t){
        return repository.save(t);
    }

    public List<Transaction> listar(){
        return repository.findAll();
    }
}