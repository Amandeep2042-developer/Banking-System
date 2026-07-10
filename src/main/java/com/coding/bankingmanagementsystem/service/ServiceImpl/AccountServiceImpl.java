package com.coding.bankingmanagementsystem.service.ServiceImpl;

import com.coding.bankingmanagementsystem.dto.AccountRequestDto;
import com.coding.bankingmanagementsystem.dto.AccountResponseDto;
import com.coding.bankingmanagementsystem.entity.Account;
import com.coding.bankingmanagementsystem.entity.BankUser;
import com.coding.bankingmanagementsystem.entity.Customer;
import com.coding.bankingmanagementsystem.repository.AccountRepository;
import com.coding.bankingmanagementsystem.repository.BankUserRepository;
import com.coding.bankingmanagementsystem.service.AccountService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {
    private final AccountRepository accountRepository;
private  final ModelMapper modelMapper ;
    private final BankUserRepository bankUserRepository;
//

    @Transactional
    @Override
    public AccountResponseDto createNewAccount(AccountRequestDto dto) {
        BankUser principal = (BankUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        BankUser bankUser = bankUserRepository
                .findById(principal.getId())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));


        Customer customer = bankUser.getCustomer();


        if (customer == null) {
            throw new IllegalArgumentException("Customer not found");
        }

        Account account = new Account();
        account.setAccountType(dto.getAccountType());
        account.setBalance(dto.getBalance());

        account.setCustomer(customer);
        customer.getAccounts().add(account);

        accountRepository.save(account);

        AccountResponseDto response = new AccountResponseDto();

        response.setAccountType(account.getAccountType());
        response.setBalance(account.getBalance());
        response.setAccountNumber(account.getAccountNumber());
        response.setStatus(account.getStatus());

        return response;
    }

    @Override
    public AccountResponseDto viewCurrentUserAccount(Long id) {

        BankUser bankUser = bankUserRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        Customer customer = bankUser.getCustomer();
        if (customer == null) {
            throw new IllegalArgumentException("Customer not found");
        }

        if (customer.getAccounts().isEmpty()) {
            throw new IllegalArgumentException("No Account Found");
        }

        Account account = customer.getAccounts().get(0);

        return modelMapper.map(account , AccountResponseDto.class);
    }

}
