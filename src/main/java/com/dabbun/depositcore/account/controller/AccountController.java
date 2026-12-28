package com.dabbun.depositcore.account.controller;

import com.dabbun.depositcore.account.dto.AccountOpenRequest;
import com.dabbun.depositcore.account.dto.AccountResponse;
import com.dabbun.depositcore.account.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/accounts")
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccountResponse open(@Valid @RequestBody AccountOpenRequest request){
        return AccountResponse.from(accountService.open(request.customerId()));
    }

    @GetMapping("/{accountNo}")
    public AccountResponse findByAccountNo(@PathVariable String accountNo){
        return AccountResponse.from(accountService.findByAccountNo(accountNo));
    }
}
