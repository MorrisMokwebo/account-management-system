package com.mainstream.accountmanagementsystem.service.impl;

import com.mainstream.accountmanagementsystem.common.AccountType;
import com.mainstream.accountmanagementsystem.dao.AccountRepository;
import com.mainstream.accountmanagementsystem.dto.AccountDto;
import com.mainstream.accountmanagementsystem.entity.Account;
import com.mainstream.accountmanagementsystem.entity.User;
import com.mainstream.accountmanagementsystem.exception.ChequeAccountAlreadyExistException;
import com.mainstream.accountmanagementsystem.exception.UserNotFoundException;
import com.mainstream.accountmanagementsystem.mapper.AccountMapper;
import com.mainstream.accountmanagementsystem.service.AccountService;
import com.mainstream.accountmanagementsystem.service.UserService;
import lombok.AllArgsConstructor;
import org.mapstruct.factory.Mappers;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.util.List;
import java.util.Objects;

@Service
@AllArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final UserService userService;


    @Override
    @Transactional
    public AccountDto createAccount(AccountDto accountDto) {

        User existingUser = userService.findUserByIdentityNumber(accountDto.getIdentityNumber());

        if (Objects.isNull(existingUser)) {
            throw new UserNotFoundException("User with identityNumber: " + accountDto.getIdentityNumber() + " not found");
        }

        AccountType accountType = AccountType.getAccountType(accountDto.getAccountType());

        if (accountType.equals(AccountType.CHEQUE_ACCOUNT)) {
            checkForExistingChequeAccount(existingUser);
        }

        accountDto.setAccountNumber(generateAccountAccountNumber());

        Account newAccount = accountRepository.save(Mappers.getMapper(AccountMapper.class).fromAccountDto(accountDto));
        existingUser.addAccount(newAccount);

        return Mappers.getMapper(AccountMapper.class).toAccountDto(newAccount);
    }

    @Override
    public Account findByAccountNumber(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber);
    }

    private String generateAccountAccountNumber() {
        StringBuilder stringBuilder = new StringBuilder();

        for (int i = 1; i <= 10; i++) {
            int accountDigits = new SecureRandom().nextInt(10);
            stringBuilder.append(accountDigits);
        }

        return stringBuilder.toString();
    }

    private void checkForExistingChequeAccount(User existingUser) {
        List<Account> existingAccounts = existingUser.getAccounts();

        boolean chequeAccountExists = existingAccounts
                .stream()
                .anyMatch(chequeAccount -> chequeAccount.getAccountType()
                        .equalsIgnoreCase(AccountType.CHEQUE_ACCOUNT.name()));

        if (chequeAccountExists) {
            throw new ChequeAccountAlreadyExistException("Cheque account already exist for user with identityNumber : "
                    + existingUser.getIdentityNumber());
        }
    }
}
