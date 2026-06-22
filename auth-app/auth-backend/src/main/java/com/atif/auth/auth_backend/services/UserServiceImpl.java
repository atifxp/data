package com.atif.auth.auth_backend.services;

import com.atif.auth.auth_backend.Entities.Provider;
import com.atif.auth.auth_backend.Entities.User;
import com.atif.auth.auth_backend.dtos.UserDto;
import com.atif.auth.auth_backend.repositories.UserRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;


@RequiredArgsConstructor
@Service
public class UserServiceImpl implements UserService{
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    @Override
    public UserDto createUser(UserDto userDto) {
        if(userDto.getEmail()== null || userDto.getEmail().isBlank()) {
            throw new IllegalArgumentException("Email is required");
        }
        if(userRepository.existsByEmail(userDto.getEmail())){
            throw new IllegalArgumentException("Email Already exists");
        }

        User user = modelMapper.map(userDto,User.class);
        user.setProvider(userDto.getProvider()!=null? userDto.getProvider() : Provider.LOCAL );
        // TODO: Assign role to user for authorization
        User savedUser = userRepository.save(user);
        return modelMapper.map(savedUser,UserDto.class);
    }

    @Override
    public UserDto getUserByEmail(String email) {
        return null;
    }

    @Override
    public UserDto updateUser(String userId) {
        return null;
    }

    @Override
    public void deleteUserByUserId(String userId) {

    }

    @Override
    public UserDto getUserById(String userId) {
        return null;
    }

    @Override
    public Iterable<UserDto> getAllUsers() {
        return null;
    }
}
