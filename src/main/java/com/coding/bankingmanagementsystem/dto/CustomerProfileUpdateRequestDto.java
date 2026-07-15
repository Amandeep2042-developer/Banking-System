package com.coding.bankingmanagementsystem.dto;

import lombok.*;

import java.time.LocalDate;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CustomerProfileUpdateRequestDto {

    private String name;
    private String address;
    private LocalDate dob;
    private Long phoneNumber;

}
