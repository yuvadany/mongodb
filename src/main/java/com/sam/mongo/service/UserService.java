package com.sam.mongo.service;

import com.sam.mongo.mapper.UserMapper;
import com.sam.mongo.model.User;
import com.sam.mongo.model.dto.UserDto;
import com.sam.mongo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserMapper userMapper;

    public UserDto createUser(UserDto userDto) {
        User user = userMapper.toUser(userDto);
        User savedUser = userRepository.save(user);
        return userMapper.toUserDto(savedUser);
    }

    public List<UserDto> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::toUserDto)
                .collect(Collectors.toList());
    }

    public Optional<UserDto> getUserById(String id) {
        Optional<User> userOptional = userRepository.findById(id);
        return userOptional.map(userMapper::toUserDto);
    }
}