package com.example.IssueTracker.controller;

import com.example.IssueTracker.dto.IssueDTO;
import com.example.IssueTracker.entity.IssueEntity;
import com.example.IssueTracker.enums.IssueStatus;
import com.example.IssueTracker.mapper.IssueMapper;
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
        IssueEntity issueentity = issueService.createIssue(issue);
        return IssueMapper.toDTO(issueentity);
    }

    // Get All Issues
    @GetMapping
    public List<IssueDTO> getAllIssues() {
        List<IssueEntity> issueEntity = issueService.getAllIssues();
        return IssueMapper.toGDTO(issueEntity);
    }

    @GetMapping("/{id}")

    public IssueDTO getIssueById(@PathVariable Long id) {

        IssueEntity issueEntity = issueService.getIssueById(id);
        return IssueMapper.toDTO(issueEntity);

    }

    //assign issue to user
    @PutMapping("/{issueId}/assign/{userId}")
    public IssueDTO assignIssueToUser(@PathVariable Long issueId, @PathVariable Long userId)
    {
        IssueEntity issueEntity = issueService.assignIssueToUser(issueId,userId);
         return  IssueMapper.toDTO(issueEntity);
    }
    // Update Issue
    @PutMapping("/{id}")
    public IssueDTO updateIssue(@PathVariable Long id,
                                   @RequestBody IssueEntity issue) {

        IssueEntity issueEntity = issueService.updateIssue(id, issue);
        return IssueMapper.toDTO(issueEntity);
    }

    @PatchMapping("/{issueId}/status")
    public IssueDTO changeIssueStatus(
            @PathVariable Long issueId,
            @RequestParam IssueStatus changedStatus) {

        IssueEntity issueEntity = issueService.changeIssueStatus(issueId, changedStatus);

        return IssueMapper.toDTO(issueEntity);
    }

    // Delete Issue
    @DeleteMapping("/{id}")
    public void deleteIssue(@PathVariable Long id) {
        issueService.deleteIssue(id);
    }
}