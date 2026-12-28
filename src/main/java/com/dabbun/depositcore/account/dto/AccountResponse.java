package com.dabbun.depositcore.account.dto;

import com.dabbun.depositcore.account.domain.Account;
import com.dabbun.depositcore.account.domain.AccountStatus;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;

public record AccountResponse(
        String accountNo,
        Long customerId,
        long balance,
        AccountStatus status,
        OffsetDateTime openedAt,
        OffsetDateTime closedAt
) {

    public static AccountResponse from (Account account){
        return new AccountResponse(
                account.getAccountNo(),
                account.getCustomerId(),
                account.getBalance(),
                account.getStatus(),
                toSeoulTime(account.getOpenedAt()),
                toSeoulTime(account.getClosedAt())
        );
    }

    private static OffsetDateTime toSeoulTime(LocalDateTime time) {
        if (time == null) {
            return null;
        }
        return time.atZone(ZoneId.of("Asia/Seoul")).toOffsetDateTime();
    }

}
