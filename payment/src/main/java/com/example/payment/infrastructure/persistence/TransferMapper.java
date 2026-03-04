package com.example.payment.infrastructure.persistence;
import org.springframework.stereotype.Component;

import com.example.payment.domain.models.Transfer;

@Component
public class TransferMapper {
    private final AccountMapper accountMapper;
    public TransferMapper(AccountMapper accountMapper) {
        this.accountMapper = accountMapper;
    }

    public TransferEntity toEntity(Transfer transfer) {
        TransferEntity entity = new TransferEntity(
            transfer.getId(),
            accountMapper.toEntity(transfer.getFromAccount()),
            accountMapper.toEntity(transfer.getToAccount()),
            transfer.getAmount(),
            transfer.getStatus()
        );
        return entity;
    }

    public Transfer toDomain(TransferEntity entity) {
        Transfer transfer = new Transfer(
            entity.getId(),
            accountMapper.toDomain(entity.getFromAccount()),
            accountMapper.toDomain(entity.getToAccount()),
            entity.getAmount(),
            entity.getStatus()
        );
        return transfer;
    }
    
}
