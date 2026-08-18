package com.mainstream.accountmanagementsystem.controller;

import com.mainstream.accountmanagementsystem.common.util.ResponseBuilderUtil;
import com.mainstream.accountmanagementsystem.dto.AccountDto;
import com.mainstream.accountmanagementsystem.dto.ApiResponse;
import com.mainstream.accountmanagementsystem.service.AccountService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/account")
public class AccountController {


    private final AccountService accountService;

    @PostMapping("/create")
    public ResponseEntity<ApiResponse<AccountDto>> createAccount(@RequestBody  AccountDto accountDto){

        AccountDto account = accountService.createAccount(accountDto);

        ApiResponse<AccountDto> response = ResponseBuilderUtil
                .buildSuccessResponse(account,HttpStatus.CREATED,"Account successfully created");

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
