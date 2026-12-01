package com.akshit.Electro_Emporium.services.impl;

import com.akshit.Electro_Emporium.Entity.User;
import com.akshit.Electro_Emporium.dtos.UserDto;
import com.akshit.Electro_Emporium.services.userService;
import com.akshit.Electro_Emporium.respository.UserRespository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class userServiceImpl implements userService {
    @Autowired
    private UserRespository userRespository;
    @Autowired
   private ModelMapper mapper;
    @Override
    public UserDto createUser(UserDto userDto) {
        //generating unique user id
        int userId= UUID.randomUUID().hashCode();
        int eightDigitUserId=10_000_000 +(userId % 90_000_000);
        userDto.setUserId(eightDigitUserId);
        //converting DTO to entity
        User savedUser=dtoToEntity(userDto);
        userRespository.save(savedUser);
        UserDto newUserDto=EntityToDto(savedUser);
        return newUserDto;
    }
    @Override
    public UserDto updateUser(UserDto userDto, Integer userId) {
        User user=userRespository.findById(userId).orElseThrow(() -> new RuntimeException( "User not found with such Id"));
        user.setUserName(userDto.getUserName());
        // if you want to update email you can FOR NOW NO IMPLEMENTATION
        user.setPassword(userDto.getPassword());
        user.setAbout(userDto.getAbout());
        user.setGender(userDto.getGender());
        UserDto updatedUserDto=EntityToDto(user);
        return updatedUserDto;
    }

    @Override
    public void deleteUser(Integer userId) {
    User user=userRespository.findById(userId).orElseThrow(()-> new RuntimeException("User not found with the given Id!"));
    userRespository.delete(user);
    }

    @Override
    public List<UserDto> getAllUsers() {
        List<User> usersList=userRespository.findAll();
        List<UserDto> dtoUsersList =usersList.stream().map(user -> EntityToDto(user)).collect(Collectors.toList());
        return dtoUsersList;
    }

    @Override
    public UserDto getUserById(Integer userId) {
        User user=userRespository.findById(userId).orElseThrow(()->new RuntimeException("User not found with the given Id!"));
        return  EntityToDto(user);
    }

    @Override
    public UserDto getUserByEmail(String userEmail) {
        User user=userRespository.findByEmail(userEmail).orElseThrow(()->new RuntimeException("User not found with the given Email!"));
        return  EntityToDto(user);
    }

    @Override
    public List<UserDto> searchUser(String keyword) {
        List <User> usersList=userRespository.findByKeyword(keyword);
        List<UserDto> usersDtoList=usersList.stream().map(user -> EntityToDto(user)).collect(Collectors.toList());
        return usersDtoList;
    }
    //manual mapping methods
    private UserDto EntityToDto(User savedUser) {
//        UserDto userDto = UserDto.builder()
//                .userId(savedUser.getUserId())
//                .userName(savedUser.getUserName())
//                .email(savedUser.getEmail())
//                .password(savedUser.getPassword())
//                .about(savedUser.getAbout())
//                .Gender(savedUser.getGender())
//                .build();
        return mapper.map(savedUser,UserDto.class);
    }

    private User dtoToEntity(UserDto userDto) {
//        User userEntity = User.builder()
//                .userId(userDto.getUserId())
//                .userName(userDto.getUserName())
//                .email(userDto.getEmail())
//                .password(userDto.getPassword())
//                .Gender(userDto.getGender())
//                .about(userDto.getAbout()).build();
        return mapper.map(userDto,User.class);
    }

}
