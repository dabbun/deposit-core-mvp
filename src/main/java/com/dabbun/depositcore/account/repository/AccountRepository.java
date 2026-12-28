package com.dabbun.depositcore.account.repository;

import com.dabbun.depositcore.account.domain.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {

    // 계좌번호로 1건 찾기
    Optional<Account> findByAccountNo(String accountNo);

    // 고객번호로 목록 찾기
    List<Account> findAllByCustomerIdOrderByAccountNoAsc(Long customerId);

    // 시퀀스에서 다음 번호 받기
    @Query(value = "SELECT nextval('account_no_seq')", nativeQuery = true)
    Long getNextAccountNoSequence();
}
