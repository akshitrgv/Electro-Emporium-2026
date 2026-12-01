package com.akshit.Electro_Emporium.controllers;

import com.akshit.Electro_Emporium.dtos.UserDto;
import com.akshit.Electro_Emporium.responses.ApiResponse;
import com.akshit.Electro_Emporium.services.userService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
@Autowired
private userService userServ;
    //create user
@PostMapping
    public ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto){
        UserDto userDto1= userServ.createUser(userDto);
        return new ResponseEntity<>(userDto1, HttpStatus.CREATED);
}

    //update user
    @PutMapping("/{userId}")
    public ResponseEntity<UserDto> updateUser(@PathVariable String userId,@RequestBody UserDto userDto){
        UserDto updatedUser= userServ.updateUser(userDto,userDto.getUserId());
        return new ResponseEntity<>(updatedUser, HttpStatus.ACCEPTED);
    }

    //delete user
    @DeleteMapping("/{userId")
    public ResponseEntity<ApiResponse> deleteUser(@PathVariable String userId){
        userServ.deleteUser(Integer.parseInt(userId));
        ApiResponse message= ApiResponse.builder()
                .message("The user is deleted successfully!")
                .success(true)
                .status(HttpStatus.OK)
                .build();
        return new ResponseEntity<>(message,HttpStatus.OK);
    }

    //get all users
    @GetMapping
public ResponseEntity<List<UserDto>> getAll(){
    List<UserDto> userDtosList =userServ.getAllUsers();
    return new ResponseEntity<>(userDtosList,HttpStatus.OK);
}
    //get single user
    @GetMapping("/{userId}")
public ResponseEntity<UserDto> getUserById(@PathVariable String userId){
    UserDto userDto2=userServ.getUserById(Integer.parseInt(userId));
    return new ResponseEntity<>(userDto2,HttpStatus.FOUND);
}

    //get user by email
    @GetMapping("/email/{userId}")
    public ResponseEntity<UserDto> getUserByEmail(@PathVariable String userEmail){
        UserDto userDto2=userServ.getUserByEmail(userEmail);
        return new ResponseEntity<>(userDto2,HttpStatus.FOUND);
    }
    //search user
    @GetMapping("/search/{keywords}")
    public ResponseEntity<List<UserDto>> getSearchedUsers(@PathVariable String keywords){
     List<UserDto> searchedUsers=userServ.searchUser(keywords);
     return new ResponseEntity<>(searchedUsers,HttpStatus.FOUND);
    }
}
