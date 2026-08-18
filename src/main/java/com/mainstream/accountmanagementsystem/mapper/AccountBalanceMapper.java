package com.mainstream.accountmanagementsystem.mapper;

import com.mainstream.accountmanagementsystem.dto.AccountBalanceEnquiryDto;
import com.mainstream.accountmanagementsystem.entity.Account;
import org.mapstruct.Mapper;

@Mapper
public interface AccountBalanceMapper {
    AccountBalanceEnquiryDto toAccountBalanceEnquiryDto(Account account);
}
