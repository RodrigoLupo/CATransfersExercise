package com.example.payment.infrastructure.persistence;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface TransferJpaRepository extends JpaRepository<TransferEntity, Long> {
    @Query("SELECT t FROM TransferEntity t JOIN FETCH t.fromAccount JOIN FETCH t.toAccount WHERE t.fromAccount.id = :accountId OR t.toAccount.id = :accountId")
    List<TransferEntity> findAllByAccountId(@Param("accountId") Long accountId);
}
