package com.example.bankapp.controller;

import com.example.bankapp.entity.Account;
import com.example.bankapp.entity.Transaction;
import com.example.bankapp.service.AccountService;
import com.example.bankapp.service.TransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final TransactionService transactionService;
    private final AccountService accountService;

    public AccountController(TransactionService transactionService, AccountService accountService) {
        this.transactionService = transactionService;
        this.accountService = accountService;
    }

    // 👇 NEW endpoint
    @PostMapping
    public ResponseEntity<Account> createAccount(@RequestBody Account account) {
        Account saved = accountService.createAccount(account);
        return ResponseEntity.ok(saved);
    }

    @PostMapping("/deposit")
    public ResponseEntity<Transaction> deposit(@RequestParam String accountNumber,
                                               @RequestParam BigDecimal amount,
                                               @RequestParam(required = false) String description) {
        Transaction transaction = transactionService.deposit(accountNumber, amount, description);
        return ResponseEntity.ok(transaction);
    }

    @PostMapping("/withdraw")
    public ResponseEntity<Transaction> withdraw(@RequestParam String accountNumber,
                                                @RequestParam BigDecimal amount,
                                                @RequestParam(required = false) String description) {
        Transaction transaction = transactionService.withdraw(accountNumber, amount, description);
        return ResponseEntity.ok(transaction);
    }

    @PostMapping("/transfer")
    public ResponseEntity<String> transfer(@RequestParam String fromAccountNumber,
                                           @RequestParam String toAccountNumber,
                                           @RequestParam BigDecimal amount,
                                           @RequestParam(required = false) String description) {
        transactionService.transfer(fromAccountNumber, toAccountNumber, amount, description);
        return ResponseEntity.ok("Transfer successful");
    }
}
