package com.dabbun.depositcore.customer.controller;

import com.dabbun.depositcore.customer.dto.CustomerRegisterRequest;
import com.dabbun.depositcore.customer.dto.CustomerResponse;
import com.dabbun.depositcore.customer.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/customers")
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerResponse register(@Valid @RequestBody CustomerRegisterRequest request){
        return CustomerResponse.from(customerService.register(request.name()));
    }

}
