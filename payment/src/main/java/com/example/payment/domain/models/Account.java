package com.example.payment.domain.models;
import java.math.BigDecimal;

import com.example.payment.domain.exception.AmountBePositiveException;
import com.example.payment.domain.exception.InsufficientBalanceException;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Account {
    private final Long id;
    private final String accountNumber;
    private BigDecimal balance;

    public Boolean nonNullBalance() {
        return balance != null;
    }
    public Boolean hasSufficientBalance(BigDecimal amount) {
        return balance.compareTo(amount) >= 0;
    }
    public void debit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new AmountBePositiveException("Amount must be positive");
        }
        if (!hasSufficientBalance(amount)) {
            throw new InsufficientBalanceException("Insufficient balance");
        }
        balance = balance.subtract(amount);
    }
    public void credit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new AmountBePositiveException("Amount must be positive");
        }
        balance = balance.add(amount);
    }
}