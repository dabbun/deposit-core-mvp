package com.dabbun.depositcore.account.controller;

import com.dabbun.depositcore.account.dto.AccountListResponse;
import com.dabbun.depositcore.account.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/customers")
public class CustomerAccountController {

    private final AccountService accountService;

    @GetMapping(value = "/{customerId}/accounts")
    public AccountListResponse findAllByCustomerId(@PathVariable Long customerId) {
        return AccountListResponse.from(accountService.findAllByCustomerId(customerId));
    }
}
