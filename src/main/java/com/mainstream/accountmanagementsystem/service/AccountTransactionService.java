package com.mainstream.accountmanagementsystem.service;

import com.mainstream.accountmanagementsystem.dto.AccountBalanceEnquiryDto;
import com.mainstream.accountmanagementsystem.dto.AccountTransactionDto;

public interface AccountTransactionService {
    AccountBalanceEnquiryDto getAccountBalance(String accountNumber);
    AccountBalanceEnquiryDto transact(AccountTransactionDto accountTransactionDto);
}
