package com.example.IssueTracker.repository;

import com.example.IssueTracker.entity.IssueEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IssueRepository extends JpaRepository<IssueEntity,Long> {
}
