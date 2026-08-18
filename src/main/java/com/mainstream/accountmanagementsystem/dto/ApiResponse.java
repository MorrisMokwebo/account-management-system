package com.mainstream.accountmanagementsystem.dto;


import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.List;

@Getter
@Setter
@Builder
public class ApiResponse<T>{
    private String timestamp;
    private int status;
    private boolean success;
    private String message;
    private T data;
    private Object errors;

}
