package com.bank.account_service.controller;

import com.bank.account_service.dto.AccountDTO;
import com.bank.account_service.dto.ApiResponse;
import com.bank.account_service.entity.Account;
import com.bank.account_service.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/accounts/v1")
public class AccountController {

    @Autowired
    private AccountService service;

    @PostMapping
    public ResponseEntity<ApiResponse<Account>> create(@Valid @RequestBody AccountDTO accountDTO) {
        Account account = service.createAccount(accountDTO);
        ApiResponse<Account> response = new ApiResponse<>(
                "Account created successfully",
                account,
                LocalDateTime.now()
        );
        return new ResponseEntity<>(response, HttpStatus.CREATED);

    }

    @GetMapping
    public List<Account> getAllAccounts() {
        return service.getAllAccounts();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Account>> getAccountById(@PathVariable Long id) {
        Account account = service.getAccountById(id);
        ApiResponse<Account> response = new ApiResponse<>(
                "Account fetched successfully",
                account,
                LocalDateTime.now()
        );
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAccount(@PathVariable Long id) {
        service.deleteAccount(id);
        ApiResponse<Account> response = new ApiResponse<>(
                "Account deleted successfully",
                null,
                LocalDateTime.now()
        );
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public Account updateAccount(@PathVariable Long id, @Valid @RequestBody AccountDTO accountDTO) {
        return service.updateAccount(id, accountDTO);
    }

    @PatchMapping("/{id}")
    public Account partialUpdate(@PathVariable Long id, @RequestBody AccountDTO accountDTO) {
        return service.partialUpdate(id, accountDTO);
    }

    @GetMapping("/{id}/with-orders")
    public CompletableFuture<ResponseEntity<Map<String, Object>>> getAccountWithOrders(@PathVariable Long id) {
        return  service.getAccountWithOrders(id).thenApply(ResponseEntity::ok);
    }

}
