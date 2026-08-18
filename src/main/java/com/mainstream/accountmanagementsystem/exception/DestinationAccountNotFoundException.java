package com.mainstream.accountmanagementsystem.exception;

public class DestinationAccountNotFoundException extends RuntimeException{
    public DestinationAccountNotFoundException(String message){
        super(message);
    }
}
