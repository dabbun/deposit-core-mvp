package com.dabbun.depositcore.account.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AccountNoFormatterTest {

    @Test
    @DisplayName("빈자리를 0으로 채운다")
    void padsWithZeros() {
        assertThat(AccountNoFormatter.format(1L)).isEqualTo("110-000-000001");
    }

    @Test
    @DisplayName("7자리부터는 가운데 자리로 올라간다")
    void carriesOverToMiddlePart() {
        assertThat(AccountNoFormatter.format(1_000_000L)).isEqualTo("110-001-000000");
    }

    @Test
    @DisplayName("최댓값 999,999,999까지 변환한다")
    void formatsMaxSequence() {
        assertThat(AccountNoFormatter.format(999_999_999L)).isEqualTo("110-999-999999");
    }

    @Test
    @DisplayName("최댓값을 넘으면 예외가 발생한다")
    void throwsWhenSequenceExceedsMax() {
        assertThatThrownBy(() -> AccountNoFormatter.format(1_000_000_000L))
                .isInstanceOf(IllegalStateException.class);
    }
}