package com.example.IssueTracker.controller;

import com.example.IssueTracker.dto.UserDTO;
import com.example.IssueTracker.entity.UserEntity;
import com.example.IssueTracker.mapper.UserMapper;
import com.example.IssueTracker.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Create User
   /* @PostMapping
    public UserEntity createUser(@RequestBody UserEntity user) {
        return userService.createUser(user);
    }*/

    @PostMapping
    public UserDTO createUser(@RequestBody UserEntity user) {
        return UserMapper.toDTO(userService.createUser(user));
    }

    // Get All Users
    @GetMapping
    public List<UserDTO> getAllUsers() {
        return userService.getAllUsers()
                .stream()
                .map(UserMapper::toDTO)
                .toList();
    }

    @GetMapping("/{id}")
    public UserDTO getUserById(@PathVariable Long id) {
        UserEntity user = userService.getUserById(id);
        return UserMapper.toDTO(user);
    }

    // Delete User
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }
}