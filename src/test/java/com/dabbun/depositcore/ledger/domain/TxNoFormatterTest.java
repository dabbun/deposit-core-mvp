package com.dabbun.depositcore.ledger.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

public class TxNoFormatterTest {

    private final LocalDateTime time = LocalDateTime.of(2026,12,29,15,0);

    @Test
    @DisplayName("7자리보다 짧으면 앞을 0으로 채운다")
    void padsWithZeros() {
        assertThat(TxNoFormatter.format(time, 1L)).isEqualTo("20261229-0000001");
    }

    @Test
    @DisplayName("세 자리 번호도 7자리로 채운다")
    void padsThreeDigitSequence() {
        assertThat(TxNoFormatter.format(time, 123L)).isEqualTo("20261229-0000123");
    }

    @Test
    @DisplayName("7자리 번호는 그대로 쓴다")
    void formatsSevenDigitSequence() {
        assertThat(TxNoFormatter.format(time, 9_999_999L)).isEqualTo("20261229-9999999");
    }

    @Test
    @DisplayName("7자리를 넘어도 자르지 않는다")
    void keepsAllDigitsWhenOverSevenDigits() {
        assertThat(TxNoFormatter.format(time, 10_000_000L)).isEqualTo("20261229-10000000");
    }
}
