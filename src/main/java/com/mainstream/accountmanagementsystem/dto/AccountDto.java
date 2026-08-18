package com.mainstream.accountmanagementsystem.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AccountDto {
    private Long id;
    private String accountType;
    private String accountNumber;
    private String identityNumber;
}
