package com.mainstream.accountmanagementsystem.mapper;

import com.mainstream.accountmanagementsystem.dto.AccountDto;
import com.mainstream.accountmanagementsystem.entity.Account;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper
public interface AccountMapper {
    @Mapping(source = "account.user.identityNumber", target = "identityNumber")
    AccountDto toAccountDto(Account account);
    Account fromAccountDto(AccountDto accountDto);
}
