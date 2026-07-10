package com.coding.bankingmanagementsystem.service.ServiceImpl;

import com.coding.bankingmanagementsystem.dto.*;
import com.coding.bankingmanagementsystem.entity.BankUser;
import com.coding.bankingmanagementsystem.entity.Customer;
import com.coding.bankingmanagementsystem.repository.BankUserRepository;
import com.coding.bankingmanagementsystem.repository.CustomerRepository;
import com.coding.bankingmanagementsystem.service.BankUserService;
import com.coding.bankingmanagementsystem.util.AuthUtil;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import static org.aspectj.weaver.tools.cache.SimpleCacheFactory.enabled;


@RequiredArgsConstructor
@Service
public class BankUserServiceImpl implements BankUserService {
private  final PasswordEncoder passwordEncoder;
private final BankUserRepository bankUserRepository;
private final ModelMapper modelMapper;
private final AuthenticationManager authenticationManager;
private final AuthUtil authUtil ;

private final CustomerRepository customerRepository ;

@Transactional
    @Override
    public String registerNewUser(RegisterRequestDto registerRequestDto) {
        BankUser bankUser = BankUser.builder()
                .username(registerRequestDto.getUsername())
                .password(passwordEncoder.encode(registerRequestDto.getPassword()))
                .build();


        Customer customer = Customer.builder()
                .name(registerRequestDto.getName())
                .build();


    bankUser.setCustomer(customer);
    customer.setBankUser(bankUser);

        bankUserRepository.save(bankUser);

        return "User registered successfully.......";
    }

    @Transactional
    @Override
    public LoginResponseDto userLogin(LoginRequestDto loginRequestDto) {
        Authentication authentication = authenticationManager.
                authenticate(new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername() , loginRequestDto.getPassword()));

   BankUser bankUser = (BankUser) authentication.getPrincipal();

   String token = authUtil.generateAccessToken(bankUser);



return new LoginResponseDto(bankUser.getId() , token );



    }

    @Transactional
    @Override
    public UpdateUserResponseDto updateUser(UpdateUserRequestDto updateUserRequestDto, Long id) {
        BankUser bankUser = bankUserRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("user not found "));

       bankUser.setEnabled(updateUserRequestDto.isEnabled());
        bankUserRepository.save(bankUser);
        return  modelMapper.map(bankUser , UpdateUserResponseDto.class);
    }


}
