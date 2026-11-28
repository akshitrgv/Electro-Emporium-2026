package com.akshit.Electro_Emporium.services;

import com.akshit.Electro_Emporium.dtos.UserDto;

import java.util.List;

public interface userService {
    //create user
UserDto createUser(UserDto userDto);
    //edit user
UserDto updateUser(UserDto userDto,Integer userId);
    //delete user
void deleteUser(Integer userId);
    //get all users
List<UserDto> getAllUsers();
    //get single user by id
UserDto getUserById(Integer userId);
    //get single user by email
UserDto getUserByEmail(String userEmail);
    //search user
    List<UserDto> searchUser(String keyword);
}
