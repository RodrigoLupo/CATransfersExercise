package com.example.payment.infrastructure.persistence;

import org.springframework.stereotype.Component;

import com.example.payment.domain.models.Account;

@Component
public class AccountMapper {
    public Account toDomain(AccountEntity entity) {
        if (entity == null) {
            return null;
        }
        Account account = new Account(entity.getId(), entity.getAccountNumber(), entity.getBalance());

        return account;
     }
    public AccountEntity toEntity(Account account) {
        if (account == null) {
            return null;
        }
        AccountEntity entity = new AccountEntity(account.getId(), account.getAccountNumber(), account.getBalance());
        return entity;
    }
}
