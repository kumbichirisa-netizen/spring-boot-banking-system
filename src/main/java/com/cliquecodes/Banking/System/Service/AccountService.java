package com.cliquecodes.Banking.System.Service;

import com.cliquecodes.Banking.System.Entity.Account;
import com.cliquecodes.Banking.System.Entity.Customer;
import com.cliquecodes.Banking.System.Entity.Transaction;
import com.cliquecodes.Banking.System.Repository.AccountRepository;
import com.cliquecodes.Banking.System.Repository.CustomerRepository;
import com.cliquecodes.Banking.System.Repository.TransactionRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Transactional
    public Account deposit(String accountNumber, BigDecimal amount){
        Account account = accountRepository
                .findByAccountNumber(accountNumber)
                .orElseThrow(() ->
                        new RuntimeException("Account not found"));

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Deposit amount must be greater than zero");
        }
        account.setBalance(account.getBalance().add(amount));
        Transaction tx = new Transaction();
        tx.setAmount(amount);
        tx.setType("DEPOSIT");
        tx.setTransactionDate(
                LocalDateTime.now());
        tx.setAccount(account);

        transactionRepository.save(tx);

        return
                accountRepository.save(account);
    }



    @Transactional
    public Account withdraw(String accountNumber, BigDecimal amount){
        Account account = accountRepository
                .findByAccountNumber(accountNumber)
                .orElseThrow(() ->
                        new RuntimeException("Account not found"));

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Withdrawal amount must be greater than zero");
        }
        if (account.getBalance().compareTo(amount) < 0){
            throw new RuntimeException("Insufficient balance");
        }
        account.setBalance(account.getBalance().subtract(amount));
        Transaction tx = new Transaction();
        tx.setAmount(amount);
        tx.setType("WITHDRAWAL");
        tx.setTransactionDate(
                LocalDateTime.now());
        tx.setAccount(account);

        transactionRepository.save(tx);

        return
                accountRepository.save(account);

    }

    public Account createAccount(
            Long customerId,
            String accountNumber){

        Customer customer =
                customerRepository.findById(customerId)
                        .orElseThrow(() ->
                                new RuntimeException("Customer not found"));

        Account account = new Account();

        account.setAccountNumber(accountNumber);

        account.setBalance(BigDecimal.ZERO);

        account.setCustomer(customer);

        return accountRepository.save(account);
    }
    public Account getAccount(String accountNumber){

        return accountRepository
                .findByAccountNumber(accountNumber)
                .orElseThrow(() ->
                        new RuntimeException("Account not found"));
    }
}
