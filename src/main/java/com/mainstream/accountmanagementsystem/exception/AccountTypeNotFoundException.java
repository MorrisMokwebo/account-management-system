package com.mainstream.accountmanagementsystem.exception;

public class AccountTypeNotFoundException extends RuntimeException{
    public AccountTypeNotFoundException(String message){
        super(message);
    }
}
