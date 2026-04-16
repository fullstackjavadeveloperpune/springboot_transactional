package com.fullstack.controller;

import com.fullstack.constants.CustomerStatus;
import com.fullstack.dto.LoginRequest;
import com.fullstack.entity.Customer;
import com.fullstack.service.ICustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
@Slf4j
public class CustomerController {


    private final ICustomerService customerService;

    @PostMapping("/signup")
    public ResponseEntity<Customer> signUp(@RequestBody @Valid Customer customer) {
        return new ResponseEntity<>(customerService.signUp(customer), HttpStatus.CREATED);
    }

    @PostMapping("/signin")
    public ResponseEntity<Boolean> signIn(@RequestBody LoginRequest loginRequest) {
        return new ResponseEntity<>(customerService.signIn(loginRequest.custEmailId(), loginRequest.custPassword()), HttpStatus.OK);
    }

    @GetMapping("/findbyid/{custId}")
    public ResponseEntity<Optional<Customer>> findById(@PathVariable long custId) {
        return new ResponseEntity<>(customerService.findById(custId), HttpStatus.OK);
    }

    @GetMapping("/findbycustomerstatus")
    public ResponseEntity<List<Customer>> findByCustomerStatus(@RequestParam(defaultValue = "ACTIVE") CustomerStatus customerStatus) {

        return new ResponseEntity<>(customerService.findCustomerByStatus(customerStatus), HttpStatus.OK);
    }


    @GetMapping("/findall")
    public ResponseEntity<List<Customer>> findAll() {
        return new ResponseEntity<>(customerService.findAll(), HttpStatus.OK);
    }

    @PatchMapping("/deposit/{custAccountNumber}/{amount}")
    public ResponseEntity<Customer> deposit(@PathVariable long custAccountNumber, @PathVariable double amount) {
        return new ResponseEntity<>(customerService.deposit(custAccountNumber, amount), HttpStatus.CREATED);
    }

    @PatchMapping("/withdraw/{custAccountNumber}/{amount}")
    public ResponseEntity<Customer> withdraw(@PathVariable long custAccountNumber, @PathVariable double amount) {
        return new ResponseEntity<>(customerService.withdraw(custAccountNumber, amount), HttpStatus.CREATED);
    }

    @GetMapping("/statuswisecustomercount")
    public ResponseEntity<Map<CustomerStatus, Long>> statusWiseCustomerCount() {
        return new ResponseEntity<>(customerService.statusWiseCustomerCount(), HttpStatus.OK);
    }

    @DeleteMapping("/deletebyid/{custId}")
    public ResponseEntity<Void> deleteById(@PathVariable long custId) {

        customerService.deleteById(custId);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
