package com.yape.financialtransaction.repository;

import com.yape.financialtransaction.repository.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    Optional<Transaction> findByTransactionExternalId(UUID transactionExternalId);
    @Modifying
    @Query("UPDATE Transaction t SET t.statusId = :statusId WHERE t.id = :transactionId")
    void updateStatusIdById(Long transactionId, Integer statusId);
}
