package com.coding.bankingmanagementsystem.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Data
@Getter
@Setter
@ToString
public class AccountRequestDto {


    private String accountType;
    private Long balance;

}
