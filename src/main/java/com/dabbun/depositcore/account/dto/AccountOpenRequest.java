package com.dabbun.depositcore.account.dto;

import jakarta.validation.constraints.NotNull;

public record AccountOpenRequest(@NotNull Long customerId) {


}
