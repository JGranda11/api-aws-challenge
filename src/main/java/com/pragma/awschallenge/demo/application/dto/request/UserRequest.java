package com.pragma.awschallenge.demo.application.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserRequest {

    @NotNull
    private String identityDocument;

    private String name;

    private String lastname;

    private String email;
}
