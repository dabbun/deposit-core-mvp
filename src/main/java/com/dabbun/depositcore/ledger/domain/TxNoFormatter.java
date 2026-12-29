package com.dabbun.depositcore.ledger.domain;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TxNoFormatter {

    private static final DateTimeFormatter YYYYMMDD_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd");

    private TxNoFormatter() {
    }

    // 날짜 + 시퀀스 숫자 → 거래번호 (예: 2026-12-29, 123 → 20261229-0000123)
    public static String format(LocalDateTime transactedAt, long sequence) {

        String date = transactedAt.format(YYYYMMDD_FORMATTER);
        String padded = String.format("%07d", sequence);

        return date + "-" + padded;
    }
}
