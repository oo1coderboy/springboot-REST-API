package com.zlUniversity.mapper;

import com.zlUniversity.dto.UserDto;
import com.zlUniversity.entity.User;

public class UserMapper {
    public static UserDto userToUserDto(User user) {
        return new UserDto(
                user.getId(),
                user.getUsername(),
                user.getPassword(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getPhone(),
                user.getProfile(),
                user.isEnable(),
                user.getUserRoles()
        );
    }

    private static User userDtoToUser(UserDto userDto){
        return new User(
                userDto.getId(),
                userDto.getUsername(),
                userDto.getPassword(),
                userDto.getFirstName(),
                userDto.getLastName(),
                userDto.getEmail(),
                userDto.getPhone(),
                userDto.getProfile(),
                userDto.getEnable(),
                userDto.getUserRoles()
        );
    }
}
