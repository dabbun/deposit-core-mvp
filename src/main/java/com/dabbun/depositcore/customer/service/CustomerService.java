package com.dabbun.depositcore.customer.service;

import com.dabbun.depositcore.customer.domain.Customer;
import com.dabbun.depositcore.customer.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;

    @Transactional
    public Customer register(String name){
        Customer customer = new Customer(name);
        return customerRepository.save(customer);
    }
}
