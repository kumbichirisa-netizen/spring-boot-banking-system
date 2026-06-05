package com.cliquecodes.Banking.System.Controller;

import com.cliquecodes.Banking.System.Dto.CreateAccountRequest;
import com.cliquecodes.Banking.System.Dto.DepositRequest;
import com.cliquecodes.Banking.System.Dto.WithdrawRequest;
import com.cliquecodes.Banking.System.Entity.Account;
import com.cliquecodes.Banking.System.Repository.AccountRepository;
import com.cliquecodes.Banking.System.Service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {
    private final AccountService accountService;
    private final AccountRepository accountRepository;

    @PostMapping
    public Account createAccount(@RequestBody CreateAccountRequest request){
        return accountService.createAccount(
                request.getCustomerId(),
                request.getAccountNumber());
    }

    @PostMapping("/deposit")
    public Account deposit(
            @RequestBody DepositRequest request){

        return accountService.deposit(
                request.getAccountNumber(),
                request.getAmount());
    }

    @PostMapping("/withdraw")
    public Account withdraw(
            @RequestBody WithdrawRequest request){

        return accountService.withdraw(
                request.getAccountNumber(),
                request.getAmount());
    }


    @GetMapping("/{accountNumber}")
    public Account getAccount(
            @PathVariable String accountNumber){

        return accountRepository
                .findByAccountNumber(accountNumber)
                .orElseThrow(() ->
                        new RuntimeException("Account not found"));
    }




}
