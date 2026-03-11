package com.example.IssueTracker.controller;

import com.example.IssueTracker.dto.IssueDTO;
import com.example.IssueTracker.entity.IssueEntity;
import com.example.IssueTracker.enums.IssueStatus;
import com.example.IssueTracker.service.IssueService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/issues")
public class IssueController {

    private final IssueService issueService;

    public IssueController(IssueService issueService) {
        this.issueService = issueService;
    }

    // Create Issue
    @PostMapping
    public IssueDTO createIssue(@RequestBody IssueEntity issue) {
        return issueService.createIssue(issue);
    }

    // Get All Issues
    @GetMapping
    public List<IssueDTO> getAllIssues() {
        return issueService.getAllIssues();
    }

    @GetMapping("/{id}")
    public IssueEntity getIssueById(@PathVariable Long id) {
        return issueService.getIssueById(id);
    }

    //assign issue to user
    @PutMapping("/{issueId}/assign/{userId}")
    public IssueEntity assignIssueToUser(@PathVariable Long issueId, @PathVariable Long userId) {
        return issueService.assignIssueToUser(issueId, userId);
    }

    // Update Issue
    @PutMapping("/{id}")
    public IssueEntity updateIssue(@PathVariable Long id,
                                   @RequestBody IssueEntity issue) {
        return issueService.updateIssue(id, issue);
    }

    @PatchMapping("/{issueId}/status")
    public IssueEntity changeIssueStatus(
            @PathVariable Long issueId,
            @RequestParam IssueStatus changedStatus) {

        return issueService.changeIssueStatus(issueId, changedStatus);
    }

    // Delete Issue
    @DeleteMapping("/{id}")
    public void deleteIssue(@PathVariable Long id) {
        issueService.deleteIssue(id);
    }
}