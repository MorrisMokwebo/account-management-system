package com.mainstream.accountmanagementsystem.exception;

public class ChequeAccountAlreadyExistException extends RuntimeException{
    public ChequeAccountAlreadyExistException(String message){
        super(message);
    }
}
