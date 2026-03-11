package com.example.IssueTracker.mapper;

//userentity to userdto conversion

import com.example.IssueTracker.dto.UserDTO;
import com.example.IssueTracker.entity.UserEntity;

public class UserMapper {

    public static UserDTO toDTO(UserEntity user)
    {
        UserDTO dto = new UserDTO();

        dto.setId(user.getId());
        dto.setEmail(user.getEmail());
        dto.setName(user.getName());
        dto.setRole(user.getRole());

        return dto;
    }
}
