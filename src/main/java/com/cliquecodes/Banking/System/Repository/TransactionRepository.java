package com.cliquecodes.Banking.System.Repository;

import com.cliquecodes.Banking.System.Entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}
