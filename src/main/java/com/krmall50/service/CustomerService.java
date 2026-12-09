package com.krmall50.service;

import com.krmall50.model.Category;
import com.krmall50.model.Customer;
import com.krmall50.model.Game;
import com.krmall50.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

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
    public Long save(Customer customer){
        if(customer == null) return null;
        if(customer.getName() == null) return null;
        if(customer.getEmail() == null) return null;
        return customerRepository.save(customer);
    }

    public Long remove(Customer customer){
        if(!exists(customer)) return null;
        return customerRepository.remove(customer);
    }

    public Long update(Customer customer){
        if(!exists(customer)) return null;
        return customerRepository.update(customer);
    }
    public List<Customer> findAll(){
        return customerRepository.findAll();
    }

    protected boolean exists(Customer customer){
        if(customer == null) return false;
        Customer customer1 = customerRepository.find(customer.getId());
        if (customer1 == null) return false;
        return customer1.getId() == customer.getId();
    }
}
