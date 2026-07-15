package com.coding.bankingmanagementsystem.service.ServiceImpl;

import com.coding.bankingmanagementsystem.dto.CustomerProfileUpdateRequestDto;
import com.coding.bankingmanagementsystem.dto.CustomerProfileUpdateResponseDto;
import com.coding.bankingmanagementsystem.entity.BankUser;
import com.coding.bankingmanagementsystem.entity.Customer;
import com.coding.bankingmanagementsystem.repository.CustomerRepository;
import com.coding.bankingmanagementsystem.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

@Service
@RequiredArgsConstructor
@Transactional
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;
    private final ModelMapper modelMapper;

    @Override
    public CustomerProfileUpdateResponseDto updateUserProfile(CustomerProfileUpdateRequestDto customerProfileUpdateRequestDto) {
        BankUser principal = (BankUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        Customer customer = customerRepository.findById(principal.getId()).orElseThrow(() -> new IllegalArgumentException("Customer not found"));


                customer.setDob(customerProfileUpdateRequestDto.getDob());
customer.setName(customerProfileUpdateRequestDto.getName());
                customer.setAddress(customerProfileUpdateRequestDto.getAddress());
                customer.setPhoneNumber(customerProfileUpdateRequestDto.getPhoneNumber());
        System.out.println(customer.getDob());

        customerRepository.save(customer);


        return modelMapper.map(customer , CustomerProfileUpdateResponseDto.class);
    }

    @Override
    public CustomerProfileUpdateResponseDto myProfile() {
        BankUser bankUser = (BankUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
         Customer customer = customerRepository.findById(bankUser.getId()).orElseThrow(() -> new IllegalArgumentException("Customer not found "));

return  modelMapper.map(customer, CustomerProfileUpdateResponseDto.class);

    }
}
