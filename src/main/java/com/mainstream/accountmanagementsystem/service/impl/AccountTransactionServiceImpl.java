package com.mainstream.accountmanagementsystem.service.impl;

import com.mainstream.accountmanagementsystem.common.TransactionType;
import com.mainstream.accountmanagementsystem.dao.AccountRepository;
import com.mainstream.accountmanagementsystem.dao.AccountTransactionRepository;
import com.mainstream.accountmanagementsystem.dto.AccountBalanceEnquiryDto;
import com.mainstream.accountmanagementsystem.dto.AccountTransactionDto;
import com.mainstream.accountmanagementsystem.entity.Account;
import com.mainstream.accountmanagementsystem.exception.AccountNotFoundException;
import com.mainstream.accountmanagementsystem.exception.InvalidAmountException;
import com.mainstream.accountmanagementsystem.mapper.AccountBalanceMapper;
import com.mainstream.accountmanagementsystem.mapper.AccountTransactionMapper;
import com.mainstream.accountmanagementsystem.service.AccountService;
import com.mainstream.accountmanagementsystem.service.AccountTransactionService;
import com.mainstream.accountmanagementsystem.strategy.AccountTransactionContext;
import com.mainstream.accountmanagementsystem.strategy.AccountTransactionStrategy;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.mapstruct.factory.Mappers;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

import static com.mainstream.accountmanagementsystem.common.util.AccountUtil.isAmountGreaterThanZero;

@Log4j2
@Service
@AllArgsConstructor
public class AccountTransactionServiceImpl implements AccountTransactionService {

    private final AccountService accountService;
    private final AccountRepository accountRepository;
    private final AccountTransactionRepository accountTransactionRepository;
    private final AccountTransactionContext accountTransactionContext;


    @Override
    public AccountBalanceEnquiryDto getAccountBalance(String accountNumber) {

        Account existingAccount = accountService.findByAccountNumber(accountNumber);

        checkAccountExists(accountNumber,existingAccount);

        return Mappers.getMapper(AccountBalanceMapper.class).toAccountBalanceEnquiryDto(existingAccount);
    }

    @Override
    @Transactional
    public AccountBalanceEnquiryDto transact(AccountTransactionDto accountTransactionDto) {

        if(!isAmountGreaterThanZero(accountTransactionDto.getAmount())){
            throw new InvalidAmountException("Transaction amount should be greater than Zero");
        }

        Account account = accountService.findByAccountNumber(accountTransactionDto.getAccountNumber());

        checkAccountExists(accountTransactionDto.getAccountNumber(), account);

        TransactionType transactionType = TransactionType.getTransactionType(accountTransactionDto.getTransactionType());

        AccountTransactionStrategy accountTransactionStrategy = accountTransactionContext.getStrategy(transactionType);

        Account updatedAccount = accountRepository.save(accountTransactionStrategy.transact(accountTransactionDto, account));

        accountTransactionRepository.save(Mappers.getMapper(AccountTransactionMapper.class).fromAccountTransactionDto(accountTransactionDto));

        return Mappers.getMapper(AccountBalanceMapper.class).toAccountBalanceEnquiryDto(updatedAccount);
    }

    private void checkAccountExists(String accountNumber, Account account) {
        if (Objects.isNull(account)) {
            throw new AccountNotFoundException("Account number: " + accountNumber + " not found");
        }
    }

}
