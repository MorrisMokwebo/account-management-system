package com.mainstream.accountmanagementsystem.common.util;

import com.mainstream.accountmanagementsystem.dto.ApiResponse;
import lombok.experimental.UtilityClass;
import org.springframework.http.HttpStatus;

import java.time.Instant;

@UtilityClass
public class ResponseBuilderUtil {

    public  <T> ApiResponse<T> buildSuccessResponse(T data,HttpStatus httpStatus, String message) {
        return ApiResponse.<T>builder()
                .timestamp(Instant.now().toString())
                .status(httpStatus.value())
                .success(true)
                .message(message)
                .data(data)
                .build();
    }
}
