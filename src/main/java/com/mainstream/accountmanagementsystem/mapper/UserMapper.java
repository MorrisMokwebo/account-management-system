package com.mainstream.accountmanagementsystem.mapper;

import com.mainstream.accountmanagementsystem.dto.RegisterUserDto;
import com.mainstream.accountmanagementsystem.dto.RegisterUserResponseDto;
import com.mainstream.accountmanagementsystem.dto.UserDto;
import com.mainstream.accountmanagementsystem.entity.AuthUser;
import com.mainstream.accountmanagementsystem.entity.User;
import com.mainstream.accountmanagementsystem.service.JwtService;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(imports = {JwtService.class})
public interface UserMapper {
    UserDto toUserDto(User user);
    User fromUserDto(UserDto userDto);
    User fromRegisterUserDto(RegisterUserDto registerUserDto);

    @Mapping(source = "authUser.user.firstName",target = "firstName")
    @Mapping(source = "authUser.user.lastName",target = "lastName")
    RegisterUserResponseDto toRegisterUserResponseDto(AuthUser authUser);

}