package com.example.IssueTracker.repository;

import com.example.IssueTracker.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface UserRepository extends JpaRepository<UserEntity,Long> {
    List<UserEntity> findAllByEmailIsIn(Collection<String> emails);
}
