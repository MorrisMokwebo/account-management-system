package com.mainstream.accountmanagementsystem.controller;

import com.mainstream.accountmanagementsystem.common.util.ResponseBuilderUtil;
import com.mainstream.accountmanagementsystem.dto.*;
import com.mainstream.accountmanagementsystem.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/user")
public class UserController {

    private final UserService userService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<UserDto>>> retrieveAllUsers(){

        List<UserDto> users = userService.getUsers();

        ApiResponse<List<UserDto>> response = ResponseBuilderUtil
                .buildSuccessResponse(users,HttpStatus.OK,"Users successfully fetched");

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }


}
