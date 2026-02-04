package com.pragma.awschallenge.demo.domain.api;

import com.pragma.awschallenge.demo.domain.model.User;

import java.util.List;

public interface UserServicePort {
    User createUser(User user);
    User findById(String id);
}
