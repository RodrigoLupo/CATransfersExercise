package com.example.payment.infrastructure.persistence;

import java.util.Optional;

import org.springframework.stereotype.Component;

import com.example.payment.application.port.AccountRepository;
import com.example.payment.domain.models.Account;

@Component
public class AccountRepositoryImpl implements AccountRepository{
    private final AccountJpaRepository accountJpaRepository;
    private final AccountMapper mapper;

    public AccountRepositoryImpl(AccountJpaRepository accountJpaRepository, AccountMapper mapper) {
        this.accountJpaRepository = accountJpaRepository;
        this.mapper = mapper;
    }
    
    @Override
    public Optional<Account> findAccountById(Long id) {
        Optional<AccountEntity> account = accountJpaRepository.findById(id);
        return account.map(mapper::toDomain);
    }

    @Override
    public Account updateAccount(Account account) {
        AccountEntity entity = mapper.toEntity(account);
        AccountEntity updatedEntity = accountJpaRepository.save(entity);
        return mapper.toDomain(updatedEntity);
    }

}
