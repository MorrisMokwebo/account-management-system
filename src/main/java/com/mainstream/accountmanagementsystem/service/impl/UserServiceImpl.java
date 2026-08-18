package com.mainstream.accountmanagementsystem.service.impl;

import com.mainstream.accountmanagementsystem.dao.UserRepository;
import com.mainstream.accountmanagementsystem.dto.UserDto;
import com.mainstream.accountmanagementsystem.entity.User;
import com.mainstream.accountmanagementsystem.exception.UserAlreadyExistException;
import com.mainstream.accountmanagementsystem.mapper.UserMapper;
import com.mainstream.accountmanagementsystem.service.UserService;
import lombok.AllArgsConstructor;
import org.mapstruct.factory.Mappers;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Override
    public User findUserByIdentityNumber(String identityNumber) {
      return userRepository.findByIdentityNumber(identityNumber);
    }

    @Override
    public List<UserDto> getUsers() {
        return userRepository.findAll()
                .stream()
                .map(Mappers.getMapper(UserMapper.class)::toUserDto).toList();

    }
}
