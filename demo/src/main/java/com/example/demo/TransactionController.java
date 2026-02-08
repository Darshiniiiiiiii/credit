package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = "http://localhost:4200")
public class TransactionController {

    @Autowired
    private TransactionRepository repository;

    @Autowired
    private TransactionService transactionService; // Fixed: Properly injected service

    @GetMapping
    public List<Transaction> getAllTransactions() {
        return repository.findAll();
    }

    @PostMapping
    public Transaction createTransaction(@RequestBody Transaction transaction) {
        // 1. Send to Python AI first
        transaction = transactionService.analyzeWithAI(transaction);
        
        // 2. Save final result to MySQL
        return repository.save(transaction);
    }
}