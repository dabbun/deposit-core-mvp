package com.dabbun.depositcore.customer.dto;

import com.dabbun.depositcore.customer.domain.Customer;

import java.time.OffsetDateTime;
import java.time.ZoneId;

public record CustomerResponse(Long customerId, String name, OffsetDateTime createdAt) {

    public static CustomerResponse from(Customer customer){
        return new CustomerResponse(
                customer.getCustomerId(),
                customer.getName(),
                customer.getCreatedAt().atZone(ZoneId.of("Asia/Seoul")).toOffsetDateTime()
        );
    }
}
