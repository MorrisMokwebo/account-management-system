package com.mainstream.accountmanagementsystem.strategy.transaction.strategies;

import com.mainstream.accountmanagementsystem.common.TransactionType;
import com.mainstream.accountmanagementsystem.common.util.AccountUtil;
import com.mainstream.accountmanagementsystem.dto.AccountTransactionDto;
import com.mainstream.accountmanagementsystem.entity.Account;
import com.mainstream.accountmanagementsystem.entity.User;
import com.mainstream.accountmanagementsystem.exception.DestinationAccountNotFoundException;
import com.mainstream.accountmanagementsystem.exception.InsufficientFundException;
import com.mainstream.accountmanagementsystem.exception.SourceAccountNotFoundException;
import com.mainstream.accountmanagementsystem.strategy.AccountTransactionStrategy;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TransferTransactionStrategy implements AccountTransactionStrategy {
    @Override
    public TransactionType getTransactionType() {
        return TransactionType.TRANSFER;
    }

    @Override
    public Account transact(AccountTransactionDto accountTransactionDto, Account account) {

        User existingUser = account.getUser();

        Account sourceAccount = existingUser.getAccounts()
                .stream()
                .filter(sourceAcc -> sourceAcc.getAccountNumber().equalsIgnoreCase(accountTransactionDto.getFromAccountNumber()))
                .findFirst()
                .orElseThrow(()->new  SourceAccountNotFoundException("Source account does not exist"));

        Account destinationAccount = existingUser.getAccounts()
                .stream()
                .filter(destinationAcc -> destinationAcc.getAccountNumber().equalsIgnoreCase(accountTransactionDto.getToAccountNumber()))
                .findFirst()
                .orElseThrow(()-> new DestinationAccountNotFoundException("Destination account not found"));


        if(!AccountUtil.hasSufficientFunds(accountTransactionDto.getAmount(),sourceAccount.getBalance())){
            throw new InsufficientFundException("Source account does not sufficient funds");
        }

        sourceAccount.setBalance(sourceAccount.getBalance().subtract(accountTransactionDto.getAmount()));
        destinationAccount.setBalance(destinationAccount.getBalance().add(accountTransactionDto.getAmount()));

        existingUser.addAccount(sourceAccount);
        existingUser.addAccount(destinationAccount);


//      Source account must have sufficient funds
//		Source and destination accounts must exist
//		Transfer amount must be greater than 0

        return destinationAccount;
    }



    private boolean checkDestinationAndSourceAccount(List<Account> userAccountList) {
        return userAccountList.size() > 1;
    }
}
