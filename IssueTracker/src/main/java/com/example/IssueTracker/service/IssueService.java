package com.example.IssueTracker.service;

import com.example.IssueTracker.entity.IssueEntity;
import com.example.IssueTracker.entity.UserEntity;
import com.example.IssueTracker.enums.IssueStatus;
import com.example.IssueTracker.repository.IssueRepository;
import com.example.IssueTracker.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IssueService {

    private final IssueRepository issueRepository;
    private final UserRepository userRepository;

    public IssueService(IssueRepository issueRepository,
                        UserRepository userRepository) {
        this.issueRepository = issueRepository;
        this.userRepository = userRepository;
    }

    // Create Issue
    public IssueEntity createIssue(IssueEntity issue) {
        return issueRepository.save(issue);
    }

    // Get All Issues
    public List<IssueEntity> getAllIssues() {
        return issueRepository.findAll();
    }

    // Get Issue By Id
    public IssueEntity getIssueById(Long id) {
        return issueRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Issue not found"));
    }

    // Update Issue
    public IssueEntity updateIssue(Long id, IssueEntity updatedIssue) {

        IssueEntity existingIssue = issueRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Issue not found"));

        existingIssue.setIssuetitle(updatedIssue.getIssuetitle());
        existingIssue.setIssuedescription(updatedIssue.getIssuedescription());
        existingIssue.setIssueStatus(updatedIssue.getIssueStatus());
        existingIssue.setPriority(updatedIssue.getPriority());

        return issueRepository.save(existingIssue);
    }

    // Delete Issue
    public void deleteIssue(Long id) {
        issueRepository.deleteById(id);
    }

    public IssueEntity changeIssueStatus(Long issueId,IssueStatus changedStatus)
    {
        IssueEntity issue = issueRepository.findById(issueId)
                .orElseThrow(()->new RuntimeException("Issue not found"));

        issue.setIssueStatus(changedStatus);

        return issueRepository.save(issue);
    }

    public IssueEntity assignIssueToUser(Long issueId, Long userId) {

        //find issue
        //find user
        //assign issue to user
        IssueEntity issue = issueRepository.findById(issueId)
                .orElseThrow(()-> new RuntimeException("Issue not found"));

       UserEntity user = userRepository.findById(userId)
               .orElseThrow(()-> new RuntimeException("User not found"));

       issue.setAssignedTo(user);

        return issueRepository.save(issue);

    }
}