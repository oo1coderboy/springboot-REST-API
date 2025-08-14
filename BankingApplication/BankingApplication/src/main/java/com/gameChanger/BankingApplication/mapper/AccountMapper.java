package com.gameChanger.BankingApplication.mapper;

import com.gameChanger.BankingApplication.dto.AccountDto;
import com.gameChanger.BankingApplication.entity.Account;

public class AccountMapper {
    public static AccountDto mapToAccountDto(Account account){
        return new AccountDto(
               account.getId(),
               account.getAccountNumber(),
               account.getAccountHolder(),
               account.getBalance(),
               account.getAccountType(),
               account.getCreatedAt()
        );
    }

    public static Account mapToAccount(AccountDto accountDto){
        return new Account(
          accountDto.getId(),
          accountDto.getAccountNumber(),
          accountDto.getAccountHolderName(),
          accountDto.getBalance(),
          accountDto.getAccountType(),
          accountDto.getCreatedAt()
        );
    }
}
