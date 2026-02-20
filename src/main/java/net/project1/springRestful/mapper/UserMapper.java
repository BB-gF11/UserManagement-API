package net.project1.springRestful.mapper;

import net.project1.springRestful.dto.UserDto;
import net.project1.springRestful.entity.User;

public class UserMapper {
    //convert user jpa entity to userdto
    public static UserDto mapToUserDto(User user){
        UserDto userDto = new UserDto(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail()
        );
        return userDto;

    }
    public static User mapToUser(UserDto userDto){
        User user = new User(
                userDto.getId(),
                userDto.getFirstName(),
                userDto.getLastName(),
                userDto.getEmail()
        );
        return user;
    }
}
