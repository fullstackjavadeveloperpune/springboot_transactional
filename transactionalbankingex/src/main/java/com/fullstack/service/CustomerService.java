package com.fullstack.service;

import com.fullstack.constants.CustomerStatus;
import com.fullstack.entity.Customer;
import com.fullstack.exception.InsufficientFundException;
import com.fullstack.exception.InvalidAmountException;
import com.fullstack.exception.RecordNotFoundException;
import com.fullstack.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerService implements ICustomerService {

    private final CustomerRepository customerRepository;

    @Override
    public Customer signUp(Customer customer) {
        //
        //
        return customerRepository.save(customer);
    }

    @Override
    public boolean signIn(String custEmailId, String custPassword) {
        return customerRepository.findByCustEmailIdAndCustPassword(custEmailId, custPassword) != null;
    }

    @Override
    public Optional<Customer> findById(long custId) {
        return Optional.of(customerRepository.findById(custId).orElseThrow(() -> new RecordNotFoundException("Customer #ID Does Not Exist")));

    }

    @Override
    public List<Customer> findAll() {
        return customerRepository.findAll();
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRED)
    public Customer deposit(long custAccountNumber, double amount) {

        Customer customer = customerRepository.findByCustAccountNumber(custAccountNumber).orElseThrow(() -> new RecordNotFoundException("Customer #AccountNumber Does Not Exist"));

        if (amount <= 0) {
            throw new InvalidAmountException("Amount is not valid to do deposit");

        }


        customer.setCustAccountBalance(customer.getCustAccountBalance() + amount);

        log.info("After Deposit Cust Account Balance: " + customer.getCustAccountBalance() + amount);
        return customer;
    }

    @Override
    @Transactional(isolation = Isolation.READ_COMMITTED)
    public Customer withdraw(long custAccountNumber, double amount) {

        Customer customer = customerRepository.findByCustAccountNumber(custAccountNumber).orElseThrow(() -> new RecordNotFoundException("Customer Account Number not exist"));

        if (amount <= 0) {
            throw new InvalidAmountException("Amount not valid for withdraw");
        }


        if (customer.getCustAccountBalance() >= amount) {

            customer.setCustAccountBalance(customer.getCustAccountBalance() - amount);
        } else {
            throw new InsufficientFundException("Insufficient Fund");
        }

        return customer;
    }

    @Override
    public List<Customer> findCustomerByStatus(CustomerStatus customerStatus) {
        return customerRepository.findAll().stream().filter(customer -> customer.getCustomerStatus().equals(customerStatus)).toList();

    }

    @Override
    public Map<CustomerStatus, Long> statusWiseCustomerCount() {

        return customerRepository.findAll().stream().collect(Collectors.groupingBy(Customer::getCustomerStatus, Collectors.counting()));

    }

    @Override
    public void deleteById(long custId) {

        customerRepository.deleteById(custId);
    }
}
