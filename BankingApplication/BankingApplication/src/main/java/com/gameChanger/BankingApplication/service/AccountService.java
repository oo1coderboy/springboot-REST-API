package com.gameChanger.BankingApplication.service;

import com.gameChanger.BankingApplication.dto.AccountDto;

import java.util.List;

public interface AccountService {
    AccountDto createAccount(AccountDto accountDto);
    List<AccountDto> createBulkAccount(List<AccountDto> accountDtoList);
    AccountDto getAccountById(Long id);
    List<AccountDto> getAllAccounts();
    AccountDto deleteAccountById(Long id);
    AccountDto updatedAccountById(Long id, AccountDto updatedacountDto);
    double getAccountBalanceById(Long id) ;
    double depositMoney(Long id, double amount);
    double withDrawMoney(Long id, double amount);
}
