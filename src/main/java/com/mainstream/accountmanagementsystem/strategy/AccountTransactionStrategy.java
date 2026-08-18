package com.mainstream.accountmanagementsystem.strategy;

import com.mainstream.accountmanagementsystem.common.TransactionType;
import com.mainstream.accountmanagementsystem.dto.AccountTransactionDto;
import com.mainstream.accountmanagementsystem.entity.Account;

public interface AccountTransactionStrategy {
    TransactionType getTransactionType();
    Account transact(AccountTransactionDto accountTransactionDto, Account account);
}
