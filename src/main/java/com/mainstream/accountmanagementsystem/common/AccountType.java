package com.mainstream.accountmanagementsystem.common;

import com.mainstream.accountmanagementsystem.exception.AccountTypeNotFoundException;

import java.util.Arrays;

public enum AccountType {
    SAVINGS_ACCOUNT("savings_account"),
    CHEQUE_ACCOUNT("cheque_account");

    private final String accountType;

    AccountType(String accountType) {
        this.accountType = accountType;
    }

    public static AccountType getAccountType(String accountType){
        return Arrays.stream(AccountType.values())
                .filter(accType -> accType.accountType.equalsIgnoreCase(accountType))
                .findFirst()
                .orElseThrow(() -> new AccountTypeNotFoundException("Account type: "+ accountType +" not found"));
    }
}
