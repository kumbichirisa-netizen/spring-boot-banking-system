package com.cliquecodes.Banking.System.Controller;

import com.cliquecodes.Banking.System.Entity.Transaction;
import com.cliquecodes.Banking.System.Repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {
    private final TransactionRepository transactionRepository;

    @GetMapping
    public List<Transaction> getTransactions(){

        return transactionRepository.findAll();
    }
}
