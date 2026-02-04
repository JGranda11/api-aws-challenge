package com.pragma.awschallenge.demo.application.handler;

import com.pragma.awschallenge.demo.application.dto.request.UserRequest;
import com.pragma.awschallenge.demo.application.dto.response.UserResponse;

public interface UserHandler {
    UserResponse createUser(UserRequest request);
    UserResponse getById(String id);
}
