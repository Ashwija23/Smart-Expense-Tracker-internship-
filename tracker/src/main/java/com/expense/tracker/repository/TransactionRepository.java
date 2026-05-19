
package com.expense.tracker.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.expense.tracker.entity.Transaction;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Integer> {

    // View all transactions of user
    List<Transaction> findByUsername(String username);

    // Filter by type
    List<Transaction> findByUsernameAndType(String username, String type);

    // Filter by category
    List<Transaction> findByUsernameAndCategory(String username, String category);

    // Search by title
    List<Transaction> findByUsernameAndTitleContaining(String username, String title);
}