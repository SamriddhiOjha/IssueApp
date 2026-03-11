package com.example.IssueTracker.service;

import com.example.IssueTracker.entity.UserEntity;
import com.example.IssueTracker.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

//first that we do in a class is that we create an object of another class
//that is required and then use a constructor to initialize the object.

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserEntity createUser(UserEntity user) {
        return userRepository.save(user);
    }

    public List<UserEntity> getAllUsers() {
        return userRepository.findAll();
    }

    public UserEntity getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}