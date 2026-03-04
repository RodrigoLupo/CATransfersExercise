package com.example.payment.application.port;

import java.util.List;

import com.example.payment.domain.models.Transfer;

public interface TransferRepository {
    Transfer saveTransfer(Transfer transfer);
    List<Transfer> findAllTransfersByAccount(Long accountId);
}
