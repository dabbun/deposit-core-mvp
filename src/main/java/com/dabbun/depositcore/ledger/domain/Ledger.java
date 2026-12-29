package com.dabbun.depositcore.ledger.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Immutable;

import java.time.LocalDateTime;


@Entity
@Getter
@Immutable
@Table(name = "ledger")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Ledger {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ledgerId;

    @NotNull
    private Long accountId;

    @NotNull
    private String txNo;

    @NotNull
    @Enumerated(value = EnumType.STRING)
    private TxType txType;

    private long amount;

    private long balanceAfter;

    private String counterpartyAccountNo;

    @NotNull
    private LocalDateTime transactedAt;

    public Ledger(Long accountId,
                  String txNo,
                  TxType txType,
                  long amount,
                  long balanceAfter,
                  String counterpartyAccountNo,
                  LocalDateTime transactedAt){
        this.accountId = accountId;
        this.txNo = txNo;
        this.txType = txType;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.counterpartyAccountNo = counterpartyAccountNo;
        this.transactedAt = transactedAt;
    }
}
