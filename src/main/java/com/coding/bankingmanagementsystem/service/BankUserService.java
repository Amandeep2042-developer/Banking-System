package com.coding.bankingmanagementsystem.service;

import com.coding.bankingmanagementsystem.dto.*;

import java.util.List;


public interface BankUserService {
    String registerNewUser(RegisterRequestDto registerRequestDto);

    LoginResponseDto userLogin(LoginRequestDto loginRequestDto);

    UpdateUserResponseDto updateUser(UpdateUserRequestDto updateUserRequestDto, Long id);


    UpdateUserResponseDto updateStatus(UpdateUserRequestDto updateUserRequestDto);

    List<CustomerProfileUpdateResponseDto> viewAllCustomers();

    String addNewAdmin(AddAdminRequestDto addAdminRequestDto);
}
