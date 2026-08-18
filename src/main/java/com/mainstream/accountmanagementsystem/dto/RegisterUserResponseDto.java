package com.mainstream.accountmanagementsystem.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterUserResponseDto {
    private String firstName;
    private String lastName;
    private String username;
}
