package com.example.payment.domain.models;
import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Transfer {
    private final Long id;
    private final Account fromAccount;
    private final Account toAccount;
    private final BigDecimal amount;
    private final StatusTransfer status;
}
