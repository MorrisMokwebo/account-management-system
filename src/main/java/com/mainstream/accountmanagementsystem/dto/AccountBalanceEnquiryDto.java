package com.mainstream.accountmanagementsystem.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class AccountBalanceEnquiryDto {
    private Long id;
    private String accountType;
    private String accountNumber;
    private BigDecimal balance;
}
