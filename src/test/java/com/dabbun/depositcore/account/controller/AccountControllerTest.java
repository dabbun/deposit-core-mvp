package com.dabbun.depositcore.account.controller;

import com.dabbun.depositcore.account.domain.Account;
import com.dabbun.depositcore.account.service.AccountService;
import com.dabbun.depositcore.customer.domain.Customer;
import com.dabbun.depositcore.customer.repository.CustomerRepository;
import org.springframework.transaction.annotation.Transactional;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class AccountControllerTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    CustomerRepository customerRepository;

    @Autowired
    AccountService accountService;

    @Test
    @DisplayName("고객번호가 없으면 400을 반환한다")
    void openWithoutCustomerId() throws Exception {
        mockMvc.perform(post("/accounts")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                        }
                        """
                ))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("INVALID_REQUEST"));
    }

    @Test
    @DisplayName("없는 고객이면 404를 반환한다")
    void openWithUnknownCustomer() throws Exception {
        mockMvc.perform(post("/accounts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                            "customerId" : 999999
                        }
                        """
                        ))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("CUSTOMER_NOT_FOUND"));
    }

    @Test
    @DisplayName("고객번호를 보내면 계좌가 개설된다")
    void open() throws Exception {
        Customer customer = customerRepository.save(new Customer("김다빈"));

        mockMvc.perform(post("/accounts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            { "customerId": %d }
                            """.formatted(customer.getCustomerId())))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.accountNo").exists())
                .andExpect(jsonPath("$.balance").value(0))
                .andExpect(jsonPath("$.status").value("ACTIVE"));
    }

    @Test
    @DisplayName("계좌번호로 조회한다")
    void findByAccountNo() throws Exception{
        Customer customer = customerRepository.save(new Customer("김다빈"));
        String accountNo = accountService.open(customer.getCustomerId()).getAccountNo();

        mockMvc.perform(get("/accounts/{accountNo}", accountNo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accountNo").value(accountNo));
    }

    @Test
    @DisplayName("없는 계좌면 404를 반환한다")
    void findByUnknownAccountNo() throws Exception {
        mockMvc.perform(get("/accounts/{accountNo}", "110-999-999999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("ACCOUNT_NOT_FOUND"));
    }
}