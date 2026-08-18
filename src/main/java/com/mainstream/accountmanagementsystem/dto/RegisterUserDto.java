package com.mainstream.accountmanagementsystem.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class RegisterUserDto {
    private String firstName;
    private String lastName;
    private String identityNumber;
    private String cellNumber;
    private String username;
    private String password;
}
