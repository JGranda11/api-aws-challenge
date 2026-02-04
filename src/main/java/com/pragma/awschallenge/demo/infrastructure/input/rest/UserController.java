package com.pragma.awschallenge.demo.infrastructure.input.rest;

import com.pragma.awschallenge.demo.application.dto.request.UserRequest;
import com.pragma.awschallenge.demo.application.dto.response.UserResponse;
import com.pragma.awschallenge.demo.application.handler.UserHandler;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/users")
@RequiredArgsConstructor
public class UserController {
    private final UserHandler userHandler;

    @PostMapping
    public ResponseEntity<UserResponse> createUser(@RequestBody @Valid UserRequest owner){
        return ResponseEntity.status(HttpStatus.CREATED).body(userHandler.createUser(owner));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUser(@PathVariable String id){
        return ResponseEntity.ok(
          userHandler.getById(id)
        );
    }

}
