package com.gameChanger.BankingApplication.service.impl;

import com.gameChanger.BankingApplication.dto.AccountDto;
import com.gameChanger.BankingApplication.entity.Account;
import com.gameChanger.BankingApplication.exception.AccountBalanceIsNotEnoughException;
import com.gameChanger.BankingApplication.exception.AccountNotFoundException;
import com.gameChanger.BankingApplication.mapper.AccountMapper;
import com.gameChanger.BankingApplication.repository.AccountRepository;
import com.gameChanger.BankingApplication.service.AccountService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class AccountServiceImpl implements AccountService {
    private AccountRepository accountRepository;

    @Override
    public AccountDto createAccount(AccountDto accountDto) {
        // 1. create the account
        Account account = AccountMapper.mapToAccount(accountDto);
        // 2. save it to the db
        Account savedAccount = accountRepository.save(account) ;
        // 3. return the response
        return AccountMapper.mapToAccountDto(savedAccount);
    }

    @Override
    public List<AccountDto> createBulkAccount(List<AccountDto> accountDtoList) {
        List<Account> accounts = accountDtoList.stream().map(AccountMapper::mapToAccount).collect(Collectors.toList());
        List<Account> savedAccounts = accountRepository.saveAll(accounts);

        List<AccountDto> res = savedAccounts.stream().map(AccountMapper::mapToAccountDto).collect(Collectors.toList());

        return res;
    }

    @Override
    public AccountDto getAccountById(Long id) {
        // 1. Check if the given ID exists, else throw exception
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException(id));

        // 2. Convert Account to AccountDto and return
        return AccountMapper.mapToAccountDto(account);
    }


    @Override
    public List<AccountDto> getAllAccounts() {
        // 1.Fetch all the list of accounts
        List<Account> fetch = accountRepository.findAll();
        // 2.Convert it into accountDTO
        List<AccountDto> res = fetch.stream()
                .map(AccountMapper::mapToAccountDto)
                .collect(Collectors.toList());
        // 3.Return it as a response
        return res;
    }

    @Override
    public AccountDto deleteAccountById(Long id) {
        // 1. Get the account details first
        Account account = accountRepository.findById(id)
                .orElseThrow(()->new AccountNotFoundException(id)) ;
        // 2. Delete the account then
        accountRepository.deleteById(id);
        // 3. Return the account dto
        return AccountMapper.mapToAccountDto(account);
    }

    @Override
    public AccountDto updatedAccountById(Long id, AccountDto updatedacountDto) {
        // 1.Fetch the account from the db
        Account acc = accountRepository.getById(id);
        // 2.Update the account details
        acc.setAccountHolder(updatedacountDto.getAccountHolderName());
        acc.setAccountType(updatedacountDto.getAccountType());
        acc.setAccountHolder(updatedacountDto.getAccountHolderName());
        acc.setBalance(updatedacountDto.getBalance());
        acc.setCreatedAt(updatedacountDto.getCreatedAt());
        // 3.Save it to the db
        Account savedData = accountRepository.save(acc);
        // 3.Get the accountdetails
        AccountDto savedAcc = AccountMapper.mapToAccountDto(savedData);
        // 4.Return the response
        return savedAcc;
    }

    @Override
    public double getAccountBalanceById(Long id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException(id));
        return account.getBalance();
    }

    @Override
    public double depositMoney(Long id, double amount) {
        // 1. Get the information from the db tables
        Account account = accountRepository.findById(id)
                .orElseThrow(()->new AccountNotFoundException(id));
        // 2. Update the balance means just add the balance into the given amount which i fetched from the previous information based on the given id
        account.setBalance(account.getBalance()+amount);
        Account updatedData = accountRepository.save(account);
        // 3. finally going to return the updated balance for this particular user
        return updatedData.getBalance();
    }

    @Override
    public double withDrawMoney(Long id, double amount) {
        // 1. Fetch the details from the db
        Account accountInfo = accountRepository.findById(id)
                .orElseThrow(()->new AccountNotFoundException(id));

        double accBal = accountInfo.getBalance();
        if(accBal<amount){
            throw new AccountBalanceIsNotEnoughException(amount);
        } else {
            accountInfo.setBalance(accountInfo.getBalance()-amount);
            accountRepository.save(accountInfo) ;
            return accountInfo.getBalance();
        }


    }


}
