package com.fullstack.service;

import com.fullstack.constants.CustomerStatus;
import com.fullstack.entity.Customer;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface ICustomerService {

    Customer signUp(Customer customer);

    boolean signIn(String custEmailId, String custPassword);

    Optional<Customer> findById(long custId);

    List<Customer> findAll();

    Customer deposit(long custAccountNumber, double amount);

    Customer withdraw(long custAccountNumber, double amount);

    // Transfer

    List<Customer> findCustomerByStatus(CustomerStatus customerStatus);

    Map<CustomerStatus, Long> statusWiseCustomerCount();

    void deleteById(long custId);
}
