package com.example.payment.application.usecase;


import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import com.example.payment.application.port.AccountRepository;
import com.example.payment.application.port.TransferRepository;
import com.example.payment.domain.event.TransferCompletedEvent;
import com.example.payment.domain.exception.AccountNotFoundException;
import com.example.payment.domain.exception.InsufficientBalanceException;
import com.example.payment.domain.models.Account;
import com.example.payment.domain.models.StatusTransfer;
import com.example.payment.domain.models.Transfer;

import jakarta.transaction.Transactional;

@Service
public class TransferUseCase {
    private final AccountRepository accountRepository;
    private final TransferRepository transferRepository;
    private final ApplicationEventPublisher eventPublisher;
    public TransferUseCase(AccountRepository accountRepository, TransferRepository transferRepository, ApplicationEventPublisher eventPublisher ){
        this.accountRepository = accountRepository;
        this.transferRepository = transferRepository;
        this.eventPublisher = eventPublisher;
    }

    @Transactional
    public void execute(TransferCommand command){
        Account fromAccount = accountRepository.findAccountById(command.getAccountOriginId())
            .orElseThrow(() -> new AccountNotFoundException("Account not found"));
        Account toAccount = accountRepository.findAccountById(command.getAccountDestinationId())
            .orElseThrow(() -> new AccountNotFoundException("Account not found"));

        if (fromAccount.hasSufficientBalance(command.getAmount())) {
            fromAccount.debit(command.getAmount());
            toAccount.credit(command.getAmount());
            accountRepository.updateAccount(fromAccount);
            accountRepository.updateAccount(toAccount);
            var transfer = new Transfer(null, fromAccount, toAccount, command.getAmount(), StatusTransfer.PENDING);
            Transfer savedTransfer = transferRepository.saveTransfer(transfer);
            eventPublisher.publishEvent(new TransferCompletedEvent(savedTransfer));
        } else {
            throw new InsufficientBalanceException("Insufficient balance in the origin account");
        }
        
    }
}
