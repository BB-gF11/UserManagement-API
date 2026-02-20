package net.project1.springRestful.service.impl;


import net.project1.springRestful.dto.UserDto;
import net.project1.springRestful.entity.User;
import net.project1.springRestful.exception.ResourceNotFoundException;
import net.project1.springRestful.mapper.UserMapper;
import net.project1.springRestful.repository.UserRepository;
import net.project1.springRestful.service.UserService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    // without using mapper class
//    public UserDto createUser(UserDto userDto) {
//        User user = new User(
//                userDto.getId(),
//                userDto.getFirstName(),
//                userDto.getLastName(),
//                userDto.getEmail()
//        );
//        User savedUser= userRepository.save(user);
//        //convert user jpa entity to userdto
//        UserDto savedUserDto = new UserDto(
//                savedUser.getId(),
//                savedUser.getFirstName(),
//                savedUser.getLastName(),
//                savedUser.getEmail()
//        );
//
//        return savedUserDto ;
//    }
    @Override
    public UserDto createUser(UserDto userDto) {
        User user =UserMapper.mapToUser(userDto);
       User savedUser= userRepository.save(user);
       //convert user jpa entity to userdto
        UserDto savedUserDto = UserMapper.mapToUserDto(savedUser);

        return savedUserDto ;
    }

    @Override
    public UserDto getUserById(Long id) {
        User user = userRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("User","Id",id)
        );
        return UserMapper.mapToUserDto(user);
    }

    @Override
    public List<UserDto> getAllUsers() {
        List<User> users = userRepository.findAll();
        List<UserDto> usersDto = new ArrayList<>() ;
        for(User user : users){
           usersDto.add(UserMapper.mapToUserDto(user)) ;

        }
        return usersDto ;
    }

    @Override
    public UserDto updateUser(UserDto user) {
        User existingUser = userRepository.findById(user.getId()).orElseThrow(
                () -> new ResourceNotFoundException("User","id",user.getId())
        );
        existingUser.setFirstName(user.getFirstName());
        existingUser.setLastName(user.getLastName());
        existingUser.setEmail(user.getEmail());
        User updatedUser = userRepository.save(existingUser);
        return UserMapper.mapToUserDto(updatedUser);
    }

    @Override
    public void deleteUser(Long userId) {
        User existingUser = userRepository.findById(userId).orElseThrow(
                () -> new ResourceNotFoundException("User","id",userId)
        );
        userRepository.deleteById(userId);
    }
}
