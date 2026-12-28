package com.dabbun.depositcore.account.domain;

public class AccountNoFormatter {

    private static final long MAX_SEQUENCE = 999_999_999L;

    private AccountNoFormatter() {
    }

    // 시퀀스 숫자 → 계좌번호 (예: 1 → 110-000-000001)
    public static String format(long sequence) {
        if (sequence > MAX_SEQUENCE) {
            throw new IllegalStateException("계좌번호로 만들 수 있는 범위를 넘었습니다. sequence=" + sequence);
        }

        String padded = String.format("%09d", sequence);
        String front = padded.substring(0, 3);
        String back = padded.substring(3);

        return "110-" + front + "-" + back;
    }
}