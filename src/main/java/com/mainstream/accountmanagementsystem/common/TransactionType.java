package com.mainstream.accountmanagementsystem.common;


import com.mainstream.accountmanagementsystem.exception.TransactionTypeNotFoundException;

import java.util.Arrays;

public enum TransactionType {
    WITHDRAW("withdraw"),
    DEPOSIT("deposit"),
    TRANSFER("transfer");

    private final String transactionType;

    TransactionType(String transactionType) {
        this.transactionType = transactionType;
    }


    public static TransactionType getTransactionType(String transactionType){
        return Arrays.stream(TransactionType.values())
                .filter(tranType -> tranType.transactionType.equalsIgnoreCase(transactionType))
                .findFirst()
                .orElseThrow(() -> new TransactionTypeNotFoundException("Transaction type: "+ transactionType +" not found"));
    }
}
