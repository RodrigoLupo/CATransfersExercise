package com.example.payment.application.usecase;

import java.math.BigDecimal;

import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.NonNull;

@Data

public class TransferCommand {

    @NonNull
    private Long accountOriginId;

    @NonNull
    private Long accountDestinationId;

    @NonNull
    @Positive
    private BigDecimal amount;
}
