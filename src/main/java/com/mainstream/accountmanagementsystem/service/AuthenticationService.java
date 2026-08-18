package com.mainstream.accountmanagementsystem.service;

import com.mainstream.accountmanagementsystem.dto.LoginUserDto;
import com.mainstream.accountmanagementsystem.dto.LoginUserResponseDto;
import com.mainstream.accountmanagementsystem.dto.RegisterUserDto;
import com.mainstream.accountmanagementsystem.dto.RegisterUserResponseDto;

public interface AuthenticationService {
    RegisterUserResponseDto signup(RegisterUserDto registerUserDto);
    LoginUserResponseDto authenticate(LoginUserDto loginUserDto);
}
