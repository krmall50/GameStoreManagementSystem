package com.krmall50.service;

import com.krmall50.model.Customer;
import com.krmall50.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Customer find(long id){
        return customerRepository.find(id);
    }
}
