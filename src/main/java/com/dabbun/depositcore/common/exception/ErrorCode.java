package com.dabbun.depositcore.common.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {
    INVALID_REQUEST(HttpStatus.BAD_REQUEST, "요청 값이 올바르지 않습니다."),
    CUSTOMER_NOT_FOUND(HttpStatus.NOT_FOUND, "고객을 찾을 수 없습니다."),
    ACCOUNT_NOT_FOUND(HttpStatus.NOT_FOUND, "계좌를 찾을 수 없습니다."),
    ACCOUNT_CLOSED(HttpStatus.CONFLICT, "해지된 계좌입니다."),
    AMOUNT_INVALID(HttpStatus.BAD_REQUEST, "금액은 1원 이상의 정수여야 합니다.");

    private final HttpStatus httpStatus;
    private final String message;
}
