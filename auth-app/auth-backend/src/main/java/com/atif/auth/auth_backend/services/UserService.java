package com.atif.auth.auth_backend.services;

import com.atif.auth.auth_backend.dtos.UserDto;

public interface UserService {
    UserDto createUser(UserDto userDto);

    UserDto getUserByEmail(String email);

    UserDto updateUser(String userId);

    void deleteUserByUserId(String userId);

    UserDto getUserById(String userId);

    Iterable<UserDto> getAllUsers();
}
