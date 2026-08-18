package com.mainstream.accountmanagementsystem.mapper;

import com.mainstream.accountmanagementsystem.dto.AccountTransactionDto;
import com.mainstream.accountmanagementsystem.entity.AccountTransaction;
import org.mapstruct.Mapper;

@Mapper
public interface AccountTransactionMapper {
    AccountTransaction fromAccountTransactionDto(AccountTransactionDto accountTransactionDto);
}
