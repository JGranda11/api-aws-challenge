package com.pragma.awschallenge.demo.infrastructure.configuration;

import com.pragma.awschallenge.demo.domain.api.UserServicePort;
import com.pragma.awschallenge.demo.domain.spi.UserPersistencePort;
import com.pragma.awschallenge.demo.domain.usecase.UserUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {
    //configurar serviceport
    @Bean
    public UserServicePort userServicePort(UserPersistencePort userPersistencePort){
        return new UserUseCase(
                userPersistencePort
        );
    }
}
