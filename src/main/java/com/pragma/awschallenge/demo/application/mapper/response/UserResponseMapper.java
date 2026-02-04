package com.pragma.awschallenge.demo.application.mapper.response;

import com.pragma.awschallenge.demo.application.dto.response.UserResponse;
import com.pragma.awschallenge.demo.domain.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedSourcePolicy = ReportingPolicy.IGNORE,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserResponseMapper {
    UserResponse toResponse(User user);
}
