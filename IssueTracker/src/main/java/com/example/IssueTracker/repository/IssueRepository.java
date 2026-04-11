package com.example.IssueTracker.repository;

import com.example.IssueTracker.entity.IssueEntity;
import com.example.IssueTracker.entity.UserEntity;
import com.example.IssueTracker.enums.IssueStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface IssueRepository extends JpaRepository<IssueEntity,Long> {

    List<IssueEntity> findIssueEntitiesByCreatedAtAndIssueStatusInAndAssignedToIn(
            @Param("createdAt") LocalDateTime createdAt,
            @Param("issueStatus") List<IssueStatus> issueStatusList,
            @Param("assignedTo") List<UserEntity> assignedToList
    );
}
