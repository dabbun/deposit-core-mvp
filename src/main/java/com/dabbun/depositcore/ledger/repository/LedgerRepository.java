package com.dabbun.depositcore.ledger.repository;

import com.dabbun.depositcore.ledger.domain.Ledger;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface LedgerRepository extends JpaRepository<Ledger, Long> {

    // 시퀀스에서 다음 번호 받기
    @Query(value = "SELECT nextval('tx_no_seq')", nativeQuery = true)
    Long getNextTxNoSequence();

}
