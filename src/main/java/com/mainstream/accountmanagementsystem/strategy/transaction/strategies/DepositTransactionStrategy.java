package com.mainstream.accountmanagementsystem.strategy.transaction.strategies;

import com.mainstream.accountmanagementsystem.common.TransactionType;
import com.mainstream.accountmanagementsystem.dto.AccountTransactionDto;
import com.mainstream.accountmanagementsystem.entity.Account;
import com.mainstream.accountmanagementsystem.strategy.AccountTransactionStrategy;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DepositTransactionStrategy implements AccountTransactionStrategy {

    @Override
    public TransactionType getTransactionType() {
        return TransactionType.DEPOSIT;
    }

    @Override
    public Account transact(AccountTransactionDto accountTransactionDto, Account account) {

        BigDecimal increaseBalance = account.getBalance().add(accountTransactionDto.getAmount());
        account.setBalance(increaseBalance);
        return account;
    }


}
