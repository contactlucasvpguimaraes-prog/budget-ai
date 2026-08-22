package com.springia.budget_ai.controller;

import com.springia.budget_ai.entity.Transaction;
import com.springia.budget_ai.service.TransactionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @PostMapping
    public Transaction salvar(@RequestBody Transaction transaction){
        return service.salvar(transaction);
    }

    @GetMapping
    public List<Transaction> listar(){
        return service.listar();
    }
}