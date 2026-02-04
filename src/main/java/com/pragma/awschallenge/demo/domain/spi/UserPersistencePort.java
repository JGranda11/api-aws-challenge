package com.pragma.awschallenge.demo.domain.spi;

import com.pragma.awschallenge.demo.domain.model.User;

public interface UserPersistencePort {
    User saveUser(User user);
    User findByIdentityDocument(String identityDocument);
    User findByEmail(String email);
    User findById(String id);
}
