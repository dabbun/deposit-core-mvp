package com.dabbun.depositcore.account.dto;

import com.dabbun.depositcore.account.domain.Account;

import java.util.List;

public record AccountListResponse(List<AccountSummaryResponse> items) {

    public static AccountListResponse from(List<Account> accounts) {
        return new AccountListResponse(
                accounts.stream()
                        .map(AccountSummaryResponse::from)
                        .toList());
    }
}
