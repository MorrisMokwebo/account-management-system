package com.mainstream.accountmanagementsystem.strategy.transaction.strategies;

import com.mainstream.accountmanagementsystem.common.TransactionType;
import com.mainstream.accountmanagementsystem.common.util.AccountUtil;
import com.mainstream.accountmanagementsystem.dto.AccountTransactionDto;
import com.mainstream.accountmanagementsystem.entity.Account;
import com.mainstream.accountmanagementsystem.exception.InsufficientFundException;
import com.mainstream.accountmanagementsystem.strategy.AccountTransactionStrategy;
import org.springframework.stereotype.Component;

@Component
public class WithdrawTransactionStrategy implements AccountTransactionStrategy {
    @Override
    public TransactionType getTransactionType() {
        return TransactionType.WITHDRAW;
    }

    @Override
    public Account transact(AccountTransactionDto accountTransactionDto, Account account) {

        if(!AccountUtil.hasSufficientFunds(accountTransactionDto.getAmount(),account.getBalance())){
            throw new InsufficientFundException("Insufficient Balance on account: "+ account.getAccountNumber());
        }

        account.setBalance(account.getBalance().subtract(accountTransactionDto.getAmount()));

        return account;
    }
}
