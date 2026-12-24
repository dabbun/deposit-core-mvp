package com.dabbun.depositcore.customer.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CustomerRegisterRequest(@NotBlank @Size(max = 50) String name) {


}
