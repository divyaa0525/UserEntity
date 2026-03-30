package com.codespace.EasyBasket.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.codespace.EasyBasket.dtos.UserRequestDto;
import com.codespace.EasyBasket.dtos.UserResponseDto;
import com.codespace.EasyBasket.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service){
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponseDto register(@Valid @RequestBody UserRequestDto dto){
        return service.register(dto);
    }
}