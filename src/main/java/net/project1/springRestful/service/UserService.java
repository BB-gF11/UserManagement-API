package net.project1.springRestful.service;

import net.project1.springRestful.dto.UserDto;
import net.project1.springRestful.entity.User;

import java.util.List;

public interface UserService {
    UserDto createUser(UserDto user);
    UserDto getUserById(Long id);
    List<UserDto> getAllUsers();
    UserDto updateUser(UserDto user);
    void deleteUser(Long userId);
}
