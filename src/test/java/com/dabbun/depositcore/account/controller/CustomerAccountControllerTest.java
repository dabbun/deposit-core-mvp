package com.dabbun.depositcore.account.controller;

import com.dabbun.depositcore.account.service.AccountService;
import com.dabbun.depositcore.customer.domain.Customer;
import com.dabbun.depositcore.customer.repository.CustomerRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class CustomerAccountControllerTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    CustomerRepository customerRepository;

    @Autowired
    AccountService accountService;


    @Test
    @DisplayName("고객의 계좌 목록을 조회한다")
    void findAllByCustomerId() throws Exception {
        Customer customer = customerRepository.save(new Customer("김다빈"));
        String first = accountService.open(customer.getCustomerId()).getAccountNo();
        String second = accountService.open(customer.getCustomerId()).getAccountNo();

        mockMvc.perform(get("/customers/{customerId}/accounts", customer.getCustomerId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.items.length()").value(2))
                .andExpect(jsonPath("$.items[0].accountNo").value(first))
                .andExpect(jsonPath("$.items[1].accountNo").value(second));
    }

    @Test
    @DisplayName("계좌가 없는 고객을 조회한다")
    void findAllByCustomerIdWithoutAccount() throws Exception {
        Customer customer = customerRepository.save(new Customer("김다빈"));

        mockMvc.perform(get("/customers/{customerId}/accounts", customer.getCustomerId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.items").isEmpty());
    }

    @Test
    @DisplayName("없는 고객을 조회한다")
    void findAllByUnknownCustomerId() throws Exception {
        mockMvc.perform(get("/customers/{customerId}/accounts", 999999))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("CUSTOMER_NOT_FOUND"));
    }
}