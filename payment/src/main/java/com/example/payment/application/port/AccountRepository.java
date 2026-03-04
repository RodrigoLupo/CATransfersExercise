package com.example.payment.application.port;

import java.util.Optional;

import com.example.payment.domain.models.Account;

public interface AccountRepository {
    Optional<Account> findAccountById(Long accountId);
    Account updateAccount(Account account);
}
