package com.yape.financialtransaction.repository.entity;

import com.yape.financialtransaction.model.TransactionStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "financial_transaction", indexes = {
    @Index(name = "idx_transaction_external_id", columnList = "transactionExternalId")
})
@Entity
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private UUID transactionExternalId;
    private UUID accountExternalIdDebit;
    private UUID accountExternalIdCredit;
    private Integer transactionTypeId;
    @Column(precision = 19, scale = 2)
    private BigDecimal value;
    private Integer statusId;
    @CreationTimestamp
    private LocalDateTime createdAt;

    @PrePersist
    private void onCreate() {
        if (transactionExternalId == null) {
            transactionExternalId = UUID.randomUUID();
        }
        if (statusId == null) {
            statusId = TransactionStatus.PENDING.ordinal();
        }
    }
}
