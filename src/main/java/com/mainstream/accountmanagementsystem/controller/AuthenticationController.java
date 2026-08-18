package com.mainstream.accountmanagementsystem.controller;

import com.mainstream.accountmanagementsystem.common.util.ResponseBuilderUtil;
import com.mainstream.accountmanagementsystem.dto.*;
import com.mainstream.accountmanagementsystem.service.AuthenticationService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/auth/api/v1")
public class AuthenticationController {
    private final AuthenticationService authenticationService;

    @PostMapping("/signup")
    public ResponseEntity<ApiResponse<RegisterUserResponseDto>> register(@Valid @RequestBody RegisterUserDto registerUserDto){
        RegisterUserResponseDto registerUserResponseDto= authenticationService.signup(registerUserDto);

        ApiResponse<RegisterUserResponseDto> response = ResponseBuilderUtil
                .buildSuccessResponse(registerUserResponseDto,HttpStatus.CREATED,"User successfully created");

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginUserResponseDto>> login(@RequestBody LoginUserDto loginUserDto){

        LoginUserResponseDto authenticatedAccessProfile = authenticationService.authenticate(loginUserDto);

        ApiResponse<LoginUserResponseDto> response = ResponseBuilderUtil
                .buildSuccessResponse(authenticatedAccessProfile,HttpStatus.OK,"Token successfully created");

        return ResponseEntity.status(HttpStatus.OK).body(response);

    }
}

