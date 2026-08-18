package com.mainstream.accountmanagementsystem.controller;

import com.mainstream.accountmanagementsystem.common.util.ResponseBuilderUtil;
import com.mainstream.accountmanagementsystem.dto.AccountBalanceEnquiryDto;
import com.mainstream.accountmanagementsystem.dto.AccountDto;
import com.mainstream.accountmanagementsystem.dto.AccountTransactionDto;
import com.mainstream.accountmanagementsystem.dto.ApiResponse;
import com.mainstream.accountmanagementsystem.service.AccountTransactionService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/account/transaction")
public class AccountTransactionController {
    private final AccountTransactionService accountTransactionService;


    @GetMapping("/balance-enquiry/{accountNumber}")
    public ResponseEntity<ApiResponse<AccountBalanceEnquiryDto>> getAccountBalance(@PathVariable(name = "accountNumber") String accountNumber){

        AccountBalanceEnquiryDto accountBalance = accountTransactionService.getAccountBalance(accountNumber);

        ApiResponse<AccountBalanceEnquiryDto> response = ResponseBuilderUtil
                .buildSuccessResponse(accountBalance,HttpStatus.OK,"Balance successfully fetched");

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping("/transact")
    public ResponseEntity<ApiResponse<AccountBalanceEnquiryDto>> performTransaction(@RequestBody AccountTransactionDto accountTransactionDto){

        AccountBalanceEnquiryDto transact = accountTransactionService.transact(accountTransactionDto);

        ApiResponse<AccountBalanceEnquiryDto> response = ResponseBuilderUtil
                .buildSuccessResponse(transact,HttpStatus.OK,"Transaction successful");

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
