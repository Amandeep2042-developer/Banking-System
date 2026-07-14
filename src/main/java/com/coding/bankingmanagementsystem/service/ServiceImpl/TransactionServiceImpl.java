package com.coding.bankingmanagementsystem.service.ServiceImpl;

import com.coding.bankingmanagementsystem.Enum.AccountStatus;
import com.coding.bankingmanagementsystem.Enum.TransactionStatus;
import com.coding.bankingmanagementsystem.Enum.TransactionType;
import com.coding.bankingmanagementsystem.dto.*;
import com.coding.bankingmanagementsystem.entity.Account;
import com.coding.bankingmanagementsystem.entity.BankUser;
import com.coding.bankingmanagementsystem.entity.Customer;
import com.coding.bankingmanagementsystem.entity.Transaction;
import com.coding.bankingmanagementsystem.repository.AccountRepository;
import com.coding.bankingmanagementsystem.repository.BankUserRepository;
import com.coding.bankingmanagementsystem.repository.TransactionRepository;
import com.coding.bankingmanagementsystem.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService  {

    private final BankUserRepository bankUserRepository;
    private final AccountRepository accountRepository;
    private final ModelMapper modelMapper;
    private final TransactionRepository transactionRepository;


    @Transactional
    @Override
    public TransactionResponseDto deposit(DepositRequestDto depositRequestDto) {

        BankUser principal = (BankUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        BankUser bankUser = bankUserRepository.findById(principal.getId()).orElseThrow( () -> new IllegalArgumentException(" User not found "));


        Customer customer = bankUser.getCustomer();

        if (customer == null) {
            throw new IllegalArgumentException("Customer not found");
        }

        Account account = customer.getAccounts()
                .stream()
                .filter(account1 -> account1.getAccountNumber().equals(depositRequestDto.getAccountNumber()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Account  not found "));

        if(account.getAccountStatus() != AccountStatus.ACTIVE){
            throw new IllegalArgumentException("Account is not active");

        }

        if(depositRequestDto.getAmount() <= 0 ){
            throw  new IllegalArgumentException("Invalid amount");

        }

        account.setBalance(account.getBalance() + depositRequestDto.getAmount());

        accountRepository.save(account);

        Transaction transaction = new Transaction();
        transaction.setTransactionType(TransactionType.DEPOSIT);
        transaction.setTransactionStatus(TransactionStatus.SUCCESS);
        transaction.setAmount(depositRequestDto.getAmount());
         transaction.setCurrentBalance(account.getBalance());
       transaction.setDiscription(depositRequestDto.getDiscription());
      transaction.setAccount(account);

transactionRepository.save(transaction);


        return modelMapper.map(transaction , TransactionResponseDto.class);
    }


    @Transactional
    @Override
    public TransactionResponseDto withdraw(WithdrawRequestDto withdrawRequestDto) {
        BankUser principal = (BankUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        BankUser bankUser = bankUserRepository.findById(principal.getId()).orElseThrow(() -> new IllegalArgumentException("User not found "));

        Customer customer = bankUser.getCustomer();


        if(customer == null ){
            throw  new IllegalArgumentException("Customer not found");
        }

        Account account = customer.getAccounts()
                .stream()
                .filter( account1 ->  account1.getAccountNumber().equals(withdrawRequestDto.getAccountNumber()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Account not found "));

        if(account.getAccountStatus() != AccountStatus.ACTIVE){
            throw new IllegalArgumentException("Account is not active  ");

        }

        if(account.getBalance() < withdrawRequestDto.getAmount()){
           throw  new IllegalArgumentException("Insufficient balance");
        }

account.setBalance(account.getBalance() - withdrawRequestDto.getAmount());

        Transaction transaction = new Transaction();

        transaction.setTransactionType(TransactionType.WITHDRAW);
        transaction.setTransactionStatus(TransactionStatus.SUCCESS);
        transaction.setAmount(withdrawRequestDto.getAmount());
        transaction.setCurrentBalance(account.getBalance());
        transaction.setDiscription(withdrawRequestDto.getDiscription());
        transaction.setAccount(account);

        transactionRepository.save(transaction);

        return modelMapper.map(transaction , TransactionResponseDto.class);


    }

    @Transactional
    @Override
    public TransferResponseDto transfer(TransferRequestDto transferRequestDto) {
        BankUser principal = (BankUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        BankUser bankUser = bankUserRepository.findById(principal.getId()).orElseThrow(() -> new IllegalArgumentException("User not found "));

        Customer customer = bankUser.getCustomer();

       Account senderAccount = accountRepository.findByAccountNumberAndCustomer(transferRequestDto.getSenderAccount() , customer);

        if(senderAccount == null){
            throw new IllegalArgumentException("Sender Account Not Found");
        }
        if(senderAccount.getAccountStatus() != AccountStatus.ACTIVE){
            throw new IllegalArgumentException("Account is not active");
        }

 Account receiverAccount = accountRepository.findByAccountNumber(transferRequestDto.getReceiverAccount());

        if(receiverAccount == null){
            throw new IllegalArgumentException("Receiver Account Not Found");
        }

        if(receiverAccount.getAccountStatus() != AccountStatus.ACTIVE){
throw new IllegalArgumentException("Account is not active");
 }


 if(senderAccount.getBalance() < transferRequestDto.getAmount())
 {
     throw  new IllegalArgumentException("Insufficient balance ");
 }


 senderAccount.setBalance(senderAccount.getBalance() - transferRequestDto.getAmount());
 receiverAccount.setBalance(receiverAccount.getBalance() + transferRequestDto.getAmount());


        if(senderAccount.getAccountNumber()
                .equals(receiverAccount.getAccountNumber())){
            throw new IllegalArgumentException("Cannot transfer to same account");
        }

 accountRepository.save(senderAccount);
 accountRepository.save(receiverAccount);

 Transaction transaction = new Transaction();

        transaction.setTransactionType(TransactionType.TRANSFER);
        transaction.setTransactionStatus(TransactionStatus.SUCCESS);
        transaction.setAmount(transferRequestDto.getAmount());
        transaction.setCurrentBalance(senderAccount.getBalance());
        transaction.setDiscription(transferRequestDto.getDiscription());
        transaction.setAccount(senderAccount);

        transactionRepository.save(transaction);



        Transaction transaction1 = new Transaction();

        transaction1.setTransactionType(TransactionType.TRANSFER);
        transaction1.setTransactionStatus(TransactionStatus.SUCCESS);
        transaction1.setAmount(transferRequestDto.getAmount());
        transaction1.setCurrentBalance(receiverAccount.getBalance());
        transaction1.setDiscription(transferRequestDto.getDiscription() + " Received from "+ senderAccount.getAccountNumber());
        transaction1.setAccount(receiverAccount);

        transactionRepository.save(transaction1);

TransferResponseDto response = new TransferResponseDto();

response.setTransactionType(TransactionType.TRANSFER);
response.setTransactionStatus(TransactionStatus.SUCCESS);
response.setSenderAmount(transferRequestDto.getAmount());
        response.setCurrentSenderBalance(senderAccount.getBalance());
        response.setDiscription(transferRequestDto.getDiscription()+" Transferred to "+ transferRequestDto.getReceiverAccount());
response.setDateAndTime(transaction.getDateAndTime());


        return response ;


    }
}
