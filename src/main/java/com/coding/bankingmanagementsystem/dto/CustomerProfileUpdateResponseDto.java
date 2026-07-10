package com.coding.bankingmanagementsystem.dto;

import lombok.Data;

import java.time.LocalDate;

@Data


public class CustomerProfileUpdateResponseDto {

    private String name ;

    private String address;
    private Long phoneNumber;
    private LocalDate dob;
}
