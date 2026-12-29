package com.dabbun.depositcore.account.domain;

import com.dabbun.depositcore.common.exception.BusinessException;
import com.dabbun.depositcore.common.exception.ErrorCode;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Getter
@Table(name = "account")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long accountId;

    @NotNull
    private Long customerId;

    @NotNull
    @Column(unique = true, updatable = false)
    private String accountNo;

    private long balance;

    @NotNull
    @Enumerated(value = EnumType.STRING)
    private AccountStatus status;

    @NotNull
    private LocalDateTime openedAt;

    private LocalDateTime closedAt;

    public Account(Long customerId, String accountNo){
        this.customerId = customerId;
        this.accountNo = accountNo;
        this.balance = 0L;
        this.status = AccountStatus.ACTIVE;
        this.openedAt = LocalDateTime.now();
    }

    public void deposit(long amount){
        if (this.status == AccountStatus.CLOSED){
            throw new BusinessException(ErrorCode.ACCOUNT_CLOSED);
        }

        if (amount < 1) {
            throw new BusinessException(ErrorCode.AMOUNT_INVALID);
        }

        this.balance = balance + amount;
    }
}
