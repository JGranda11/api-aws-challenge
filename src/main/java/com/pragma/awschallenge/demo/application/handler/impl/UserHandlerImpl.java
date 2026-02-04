package com.pragma.awschallenge.demo.application.handler.impl;

import com.pragma.awschallenge.demo.application.dto.request.UserRequest;
import com.pragma.awschallenge.demo.application.dto.response.UserResponse;
import com.pragma.awschallenge.demo.application.handler.UserHandler;
import com.pragma.awschallenge.demo.application.mapper.request.UserRequestMapper;
import com.pragma.awschallenge.demo.application.mapper.response.UserResponseMapper;
import com.pragma.awschallenge.demo.domain.api.UserServicePort;
import com.pragma.awschallenge.demo.domain.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserHandlerImpl implements UserHandler {
    private final UserServicePort userServicePort;
    private final UserRequestMapper userRequestMapper;
    private final UserResponseMapper userResponseMapper;


    @Override
    public UserResponse createUser(UserRequest request) {
        User user = userRequestMapper.toDomain(request);

        return userResponseMapper.toResponse(
                userServicePort.createUser(user)
        );
    }

    @Override
    public UserResponse getById(String id) {
        return userResponseMapper.toResponse(
                userServicePort.findById(id)
        );
    }
}
