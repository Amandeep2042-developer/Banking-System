package com.coding.bankingmanagementsystem.security;

import com.coding.bankingmanagementsystem.repository.BankUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CustomerUserDetailService implements UserDetailsService {
private final BankUserRepository bankUserRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return bankUserRepository.findByUsername(username).orElseThrow(() -> new IllegalArgumentException("User not found"));
    }
}
