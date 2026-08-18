package com.mainstream.accountmanagementsystem.service;

import com.mainstream.accountmanagementsystem.dto.AccountDto;
import com.mainstream.accountmanagementsystem.entity.Account;

public interface AccountService {
    AccountDto createAccount(AccountDto accountDto);
    Account findByAccountNumber(String  accountNumber);
}
