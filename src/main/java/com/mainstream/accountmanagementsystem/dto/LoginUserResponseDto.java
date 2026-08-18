package com.mainstream.accountmanagementsystem.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class LoginUserResponseDto {
    private String token;
    private long expiresIn;
}
