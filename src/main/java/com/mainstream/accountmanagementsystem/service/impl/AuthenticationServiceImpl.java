package com.mainstream.accountmanagementsystem.service.impl;

import com.mainstream.accountmanagementsystem.dao.AuthUserRepository;
import com.mainstream.accountmanagementsystem.dao.UserRepository;
import com.mainstream.accountmanagementsystem.dto.LoginUserResponseDto;
import com.mainstream.accountmanagementsystem.dto.LoginUserDto;
import com.mainstream.accountmanagementsystem.dto.RegisterUserDto;
import com.mainstream.accountmanagementsystem.dto.RegisterUserResponseDto;
import com.mainstream.accountmanagementsystem.entity.AccessProfile;
import com.mainstream.accountmanagementsystem.entity.AuthUser;
import com.mainstream.accountmanagementsystem.entity.User;
import com.mainstream.accountmanagementsystem.exception.UserAlreadyExistException;
import com.mainstream.accountmanagementsystem.mapper.UserMapper;
import com.mainstream.accountmanagementsystem.service.AuthenticationService;
import com.mainstream.accountmanagementsystem.service.JwtService;
import lombok.AllArgsConstructor;
import org.mapstruct.factory.Mappers;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

@Service
@AllArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {
    private final AuthUserRepository authUserRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Override
    @Transactional
    public RegisterUserResponseDto signup(RegisterUserDto registerUserDto) {

        existingUserCheck(registerUserDto);

        User user = Mappers.getMapper(UserMapper.class).fromRegisterUserDto(registerUserDto);

        AuthUser authUser = new AuthUser();
        authUser.setUsername(registerUserDto.getUsername());
        authUser.setPassword(passwordEncoder.encode(registerUserDto.getPassword()));
        authUser.setUser(user);

        AuthUser savedUser = authUserRepository.save(authUser);

        return Mappers.getMapper(UserMapper.class).toRegisterUserResponseDto(savedUser);
    }

    private void existingUserCheck(RegisterUserDto registerUserDto) {

        if(Objects.nonNull(userRepository.findByIdentityNumber(registerUserDto.getIdentityNumber()))){
            throw new UserAlreadyExistException("User with identityNumber: "+ registerUserDto.getIdentityNumber()+" already exist");
        }


        if(authUserRepository.findByUsername(registerUserDto.getUsername()).isPresent()){
            throw new UserAlreadyExistException("Username not unique ");
        }


    }

    @Override
    public LoginUserResponseDto authenticate(LoginUserDto loginUserDto) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginUserDto.getUsername(),loginUserDto.getPassword())
        );

        AuthUser authUser = authUserRepository.findByUsername(loginUserDto.getUsername()).orElseThrow(()->
                new UsernameNotFoundException("User with username: " +loginUserDto.getUsername()+ " not found "));

        String generatedToken = jwtService.generateToken(new AccessProfile(authUser));

        return LoginUserResponseDto
                .builder()
                .token(generatedToken)
                .expiresIn(jwtService.getExpirationTime())
                .build();
    }
}
