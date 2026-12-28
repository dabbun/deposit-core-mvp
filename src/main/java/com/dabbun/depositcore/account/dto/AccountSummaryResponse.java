package com.dabbun.depositcore.account.dto;

import com.dabbun.depositcore.account.domain.Account;
import com.dabbun.depositcore.account.domain.AccountStatus;

public record AccountSummaryResponse(String accountNo, long balance, AccountStatus status) {

    public static AccountSummaryResponse from (Account account){
        return new AccountSummaryResponse(
                account.getAccountNo(),
                account.getBalance(),
                account.getStatus()
        );
    }
}
