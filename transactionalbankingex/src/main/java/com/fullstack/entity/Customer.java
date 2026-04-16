package com.fullstack.entity;

import com.fullstack.constants.CustomerStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Range;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "customer")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long custId;

    @Size(min = 2, message = "Customer Name should be atlest 2 characters")
    private String custName;

    private String custAddress;

    private long custAccountNumber;

    private double custAccountBalance;

    @Range(min = 1000000000, max = 9999999999L, message = "Contact Number must be 10 Digit")
    private long custContactNumber;

    private CustomerStatus customerStatus;

    @Email(message = "Email ID Must be valid")
    private String custEmailId;

    @Size(min = 4, message = "Customer Password should be atlest 4 characters")
    private String custPassword;

}
