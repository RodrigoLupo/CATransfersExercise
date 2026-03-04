package com.example.payment.infrastructure.persistence;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.payment.application.port.TransferRepository;
import com.example.payment.domain.models.Transfer;


@Component
public class TransferRepositoryImpl implements TransferRepository {

    private final TransferJpaRepository transferJpaRepository;
    private final TransferMapper mapper;

    public TransferRepositoryImpl(TransferJpaRepository transferJpaRepository, TransferMapper mapper){
        this.transferJpaRepository = transferJpaRepository;
        this.mapper = mapper;
    }
    
    @Override
    public Transfer saveTransfer(Transfer transfer){
        TransferEntity entity = mapper.toEntity(transfer);
        TransferEntity updatedEntity = transferJpaRepository.save(entity);
        return mapper.toDomain(updatedEntity);
    }
    @Override
    public List<Transfer> findAllTransfersByAccount(Long accountId){
        List<TransferEntity> entities = transferJpaRepository.findAllByAccountId(accountId);
        return entities.stream().map(mapper::toDomain).toList();
    }

}
