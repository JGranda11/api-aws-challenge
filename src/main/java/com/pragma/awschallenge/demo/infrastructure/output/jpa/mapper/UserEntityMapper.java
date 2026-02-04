package com.pragma.awschallenge.demo.infrastructure.output.jpa.mapper;

import com.pragma.awschallenge.demo.domain.model.User;
import com.pragma.awschallenge.demo.infrastructure.output.jpa.entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring",
        unmappedSourcePolicy = ReportingPolicy.IGNORE,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserEntityMapper {
    UserEntity toEntity(User user);
    List<UserEntity> toEntities(List<User> users);
    User toDomain(UserEntity entity);
}
