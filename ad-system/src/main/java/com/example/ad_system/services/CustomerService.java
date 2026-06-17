package com.example.ad_system.services;

import com.example.ad_system.entities.Customer;
import com.example.ad_system.repositories.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    // בדיקה האם הלקוח קיים לפי המייל שלו
    public boolean isCustomerExists(String email) {
        return customerRepository.existsById(email);
    }

    // שמירת לקוח חדש במערכת
    public Customer saveCustomer(Customer customer) {
        return customerRepository.save(customer);
    }
}