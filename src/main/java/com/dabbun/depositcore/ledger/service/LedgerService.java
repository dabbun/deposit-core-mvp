package com.dabbun.depositcore.ledger.service;

import com.dabbun.depositcore.ledger.domain.Ledger;
import com.dabbun.depositcore.ledger.domain.TxNoFormatter;
import com.dabbun.depositcore.ledger.domain.TxType;
import com.dabbun.depositcore.ledger.repository.LedgerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class LedgerService {

    private final LedgerRepository ledgerRepository;

    public String generateTxNo(LocalDateTime time){
        Long sequence = ledgerRepository.getNextTxNoSequence();

        return TxNoFormatter.format(time, sequence);
    }

    @Transactional(propagation = Propagation.MANDATORY)
    public Ledger record(
            Long accountId,
            String txNo,
            TxType txType,
            long amount,
            long balanceAfter,
            String counterpartyAccountNo,
            LocalDateTime transactedAt
    ){

        Ledger ledger = new Ledger(
                accountId,
                txNo,
                txType,
                amount,
                balanceAfter,
                counterpartyAccountNo,
                transactedAt
        );

        return ledgerRepository.save(ledger);
    }
}
