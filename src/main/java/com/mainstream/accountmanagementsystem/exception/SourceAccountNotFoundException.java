package com.mainstream.accountmanagementsystem.exception;

public class SourceAccountNotFoundException extends RuntimeException{
    public SourceAccountNotFoundException(String message){
        super(message);
    }
}
