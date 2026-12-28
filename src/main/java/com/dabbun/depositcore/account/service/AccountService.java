package com.dabbun.depositcore.account.service;

import com.dabbun.depositcore.account.domain.Account;
import com.dabbun.depositcore.account.domain.AccountNoFormatter;
import com.dabbun.depositcore.account.repository.AccountRepository;
import com.dabbun.depositcore.customer.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;

    @Transactional
    public Account open(Long customerId){
        if (!customerRepository.existsById(customerId)) {
            throw new IllegalArgumentException("존재하지 않는 고객입니다. customerId=" + customerId);
        }

        String accountNo = AccountNoFormatter.format(accountRepository.getNextAccountNoSequence());
        Account account = new Account(customerId, accountNo);

        return accountRepository.save(account);
    }
}
