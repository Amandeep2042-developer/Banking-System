package com.coding.bankingmanagementsystem.service;

import com.coding.bankingmanagementsystem.dto.*;


public interface BankUserService {
    String registerNewUser(RegisterRequestDto registerRequestDto);

    LoginResponseDto userLogin(LoginRequestDto loginRequestDto);

    UpdateUserResponseDto updateUser(UpdateUserRequestDto updateUserRequestDto, Long id);
}
