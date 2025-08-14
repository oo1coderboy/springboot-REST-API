package com.gameChanger.BankingApplication.controller;

import com.gameChanger.BankingApplication.dto.AccountDto;
import com.gameChanger.BankingApplication.service.AccountService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/accounts")
@AllArgsConstructor
@Slf4j
public class AccountController {

    private AccountService accountService;

    //CREATE THE ADD ACCOUNT API
    @PostMapping
    public ResponseEntity<AccountDto> createAccount(@RequestBody AccountDto accountDto){
        AccountDto saveAcc = accountService.createAccount(accountDto);
//        log.info("Account Created successfully! "+saveAcc.getCreatedAt());
        return ResponseEntity.ok(saveAcc);
    }

    // create the bulk account api
    @PostMapping("/bulk")
    public ResponseEntity<List<AccountDto>> createAccountInBulk(@RequestBody List<AccountDto> accountDtoList){
        List<AccountDto> accountDtoList1 = accountService.createBulkAccount(accountDtoList);

        return ResponseEntity.ok(accountDtoList1);
    }

    // create the api to fetch the account by id
    @GetMapping("{id}")
    public ResponseEntity<AccountDto> getAccountById(@PathVariable("id") Long accountId){
        AccountDto res = accountService.getAccountById(accountId);

        return ResponseEntity.ok(res);
    }

    // fetch all the accounts
    @GetMapping
    public ResponseEntity<List<AccountDto>> getAllAccountsDetails(){
        List<AccountDto> response = accountService.getAllAccounts();
        return ResponseEntity.ok(response);
    }

    // Delete the account by id
    @DeleteMapping("{id}")
    public ResponseEntity<AccountDto> deleteById(@PathVariable("id") Long accountID) {
        AccountDto deletedAccount = accountService.deleteAccountById(accountID) ;

        return ResponseEntity.ok(deletedAccount);
    }

    // update the account details by id
    @PutMapping("{id}")
    public ResponseEntity<AccountDto> updatedTheDetailsbyId(@PathVariable("id") Long accountId, @RequestBody AccountDto updatedAccount) {
        AccountDto updatedAccounts = accountService.updatedAccountById(accountId, updatedAccount);

        return ResponseEntity.ok(updatedAccounts);
    }

    // Get balance by account ID
    @GetMapping("/{id}/balance")
    public ResponseEntity<Double> getBalanceById(@PathVariable("id") Long id) {
        double balance = accountService.getAccountBalanceById(id);
        return ResponseEntity.ok(balance);
    }

    // Deposit the balance to the account
    @PatchMapping("/{id}/{bal}")
    public ResponseEntity<Double> depositAmount(@PathVariable("id") Long accountId, @PathVariable("bal") double amount) {
        double bal = accountService.depositMoney(accountId,amount);

        return ResponseEntity.ok(bal);
    }

    // Withdraw money from the account
    @PatchMapping("{id}/{amount}/withdraw")
    public ResponseEntity<Double> withdrawAmount(@PathVariable("id") Long id, @PathVariable("amount") double amount) {
        double withdraw = accountService.withDrawMoney(id,amount);

        return ResponseEntity.ok(withdraw);
    }
}
