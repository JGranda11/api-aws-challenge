package com.pragma.awschallenge.demo.domain.usecase;

import com.pragma.awschallenge.demo.domain.api.UserServicePort;
import com.pragma.awschallenge.demo.domain.exception.EntityAlreadysExistsException;
import com.pragma.awschallenge.demo.domain.exception.EntityNotFoundException;
import com.pragma.awschallenge.demo.domain.model.User;
import com.pragma.awschallenge.demo.domain.spi.UserPersistencePort;

public class UserUseCase implements UserServicePort {

    private final UserPersistencePort userPersistencePort;

    public UserUseCase(UserPersistencePort userPersistencePort) {
        this.userPersistencePort = userPersistencePort;
    }

    @Override
    public User createUser(User user) {
        validateUser(user);
        return userPersistencePort.saveUser(user);
    }

    @Override
    public User findById(String id) {
        User user = userPersistencePort.findById(id);
        if (user == null) throw new EntityNotFoundException(User.class.getSimpleName(), id);
        return user;
    }

    private void validateUser(User user){
        if(userPersistencePort.findByIdentityDocument(user.getIdentityDocument()) != null){
            throw new EntityAlreadysExistsException(String.format(
                    "An user with '%s' as identity document already exists",
                    user.getIdentityDocument()
            ));
        }
        if (userPersistencePort.findByEmail(user.getEmail()) != null){
            throw new EntityAlreadysExistsException(String.format(
                    "An user with '%s' as email already exists",
                    user.getEmail()
            ));
        }
    }
}
