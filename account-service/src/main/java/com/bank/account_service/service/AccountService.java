package com.bank.account_service.service;

import com.bank.account_service.client.OrderClient;
import com.bank.account_service.dto.AccountDTO;
import com.bank.account_service.dto.OrderDto;
import com.bank.account_service.entity.Account;
import com.bank.account_service.exception.ResourceNotFoundException;
import com.bank.account_service.repository.AccountRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.timelimiter.annotation.TimeLimiter;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;
    private final OrderClient orderClient;

    private static final Logger LOG = LoggerFactory.getLogger(AccountService.class);

    public Account createAccount(AccountDTO accountDTO) {
        Account account = new Account();
        account.setName(accountDTO.getName());
        account.setBalance(accountDTO.getBalance());
        LOG.info("Creating account for name: {}", account.getName());
        return accountRepository.save(account);
    }

    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    public Account getAccountById(Long id) {
        LOG.info("Fetching account with id: {}", id);
        return accountRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Account not found with id: " + id));
    }

    public void deleteAccount(Long id) {
        LOG.info("Deleting the account of id: {}", id);
        Account account = accountRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Account not found with id: " + id));
        accountRepository.delete(account);
    }

    public Account updateAccount(Long id, AccountDTO accountDTO) {
        Account account = accountRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Account not found with id: " + id));
        account.setName(accountDTO.getName());
        account.setBalance(accountDTO.getBalance());
        return accountRepository.save(account);
    }

    public Account partialUpdate(Long id, AccountDTO accountDTO) {
        Account account = accountRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Account not found with id: " + id));
        if (accountDTO.getName() != null) {
            account.setName(accountDTO.getName());
        }
        if (accountDTO.getBalance() != null) {
            account.setBalance(accountDTO.getBalance());
        }
        return accountRepository.save(account);
    }

    @CircuitBreaker(name = "orderService", fallbackMethod = "fallbackOrders")
    @TimeLimiter(name = "orderService")
    public CompletableFuture<Map<String, Object>> getAccountWithOrders(Long accountId) {
        return CompletableFuture.supplyAsync(() -> {
            // Calling other microservice
            List<OrderDto> orders = orderClient.getOrders(accountId);

            Map<String, Object> response = new HashMap<>();
            response.put("accountId", accountId);
            response.put("orders", orders);

            return response;
        });
    }

    public CompletableFuture<Map<String, Object>> fallbackOrders(Long accountId, Throwable ex) {
        Map<String, Object> response = new HashMap<>();
        response.put("accountId", accountId);
        response.put("orders", List.of());
        response.put("Message","Order Service is slow or down");

        return CompletableFuture.completedFuture(response);
    }


}
