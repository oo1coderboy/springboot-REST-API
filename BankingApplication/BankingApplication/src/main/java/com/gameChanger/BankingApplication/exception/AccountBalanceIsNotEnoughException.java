package com.gameChanger.BankingApplication.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.EXPECTATION_FAILED)
public class AccountBalanceIsNotEnoughException extends RuntimeException{

    public AccountBalanceIsNotEnoughException(double amount){
        super("Insufficient Balance in your account exception :"+amount);
    }
}
