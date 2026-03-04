package com.example.payment.domain.event;
import com.example.payment.domain.models.Transfer;

import lombok.Getter;

@Getter
public class TransferCompletedEvent {
    private final Transfer transfer;
    public TransferCompletedEvent(Transfer transfer) {
        this.transfer = transfer;
    }
}