package com.codespace.EasyBasket.service;

import org.springframework.stereotype.Service;

import com.codespace.EasyBasket.dtos.UserRequestDto;
import com.codespace.EasyBasket.dtos.UserResponseDto;
import com.codespace.EasyBasket.model.User;
import com.codespace.EasyBasket.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo){
        this.repo = repo;
    }

    public UserResponseDto register(UserRequestDto dto){

        User user = new User(
                null,
                dto.getName(),
                dto.getEmail(),
                dto.getPassword()
        );

        User saved = repo.save(user);

        return new UserResponseDto(
                saved.getId(),
                saved.getName(),
                saved.getEmail()
        );
    }
}