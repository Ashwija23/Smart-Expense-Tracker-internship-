package com.expense.tracker.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.expense.tracker.entity.Transaction;
import com.expense.tracker.repository.TransactionRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin("*")
public class TransactionController {

    @Autowired
    private TransactionRepository repo;

    // Add Transaction
    @PostMapping("/add")
    public Transaction addTransaction(@Valid @RequestBody Transaction t) {
        return repo.save(t);
    }

    // View Transactions by Username
    @GetMapping("/view/{username}")
    public List<Transaction> getTransactions(@PathVariable String username) {
        return repo.findByUsername(username);
    }

    // Delete Transaction
    @DeleteMapping("/delete/{id}")
    public String deleteTransaction(@PathVariable int id) {

        if (repo.existsById(id)) {
            repo.deleteById(id);
            return "Transaction Deleted Successfully";
        }

        return "Transaction Not Found";
    }

    // Update Transaction
    @PutMapping("/update/{id}")
    public Object updateTransaction(@PathVariable int id,
                                    @RequestBody Transaction t) {

        Optional<Transaction> old = repo.findById(id);

        if (old.isPresent()) {
            t.setId(id);
            return repo.save(t);
        }

        return "Transaction Not Found";
    }
}