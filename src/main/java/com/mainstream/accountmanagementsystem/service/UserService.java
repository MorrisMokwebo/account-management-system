package com.mainstream.accountmanagementsystem.service;

import com.mainstream.accountmanagementsystem.dto.UserDto;
import com.mainstream.accountmanagementsystem.entity.User;

import java.util.List;

public interface UserService {
    User findUserByIdentityNumber(String identityNumber);
    List<UserDto> getUsers();
}
