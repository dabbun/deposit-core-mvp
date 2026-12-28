package com.dabbun.depositcore.account.service;

import com.dabbun.depositcore.account.domain.Account;
import com.dabbun.depositcore.account.domain.AccountNoFormatter;
import com.dabbun.depositcore.account.repository.AccountRepository;
import com.dabbun.depositcore.common.exception.BusinessException;
import com.dabbun.depositcore.common.exception.ErrorCode;
import com.dabbun.depositcore.customer.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;

    @Transactional
    public Account open(Long customerId){
        validateCustomerExists(customerId);

        String accountNo = AccountNoFormatter.format(accountRepository.getNextAccountNoSequence());
        Account account = new Account(customerId, accountNo);

        return accountRepository.save(account);
    }

    @Transactional(readOnly = true)
    public Account findByAccountNo(String accountNo){
        return accountRepository.findByAccountNo(accountNo)
                .orElseThrow(() -> new BusinessException(ErrorCode.ACCOUNT_NOT_FOUND));
    }

    @Transactional(readOnly = true)
    public List<Account> findAllByCustomerId(Long customerId){
        validateCustomerExists(customerId);

        return accountRepository.findAllByCustomerIdOrderByAccountNoAsc(customerId);
    }

    private void validateCustomerExists(Long customerId) {
        if(!customerRepository.existsById(customerId)){
            throw new BusinessException(ErrorCode.CUSTOMER_NOT_FOUND);
        }
    }
}
