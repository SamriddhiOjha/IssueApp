package com.example.IssueTracker.controller;

import com.example.IssueTracker.dto.FilterationRelatedRequestDTO;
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
        return issueService.createIssue(issue);
    }

    // Get All Issues
    @GetMapping
    public List<IssueDTO> getAllIssues() {
        return issueService.getAllIssues();
    }

    @GetMapping("/{id}")
    public IssueDTO getIssueById(@PathVariable Long id) {

        IssueEntity issueEntity = issueService.getIssueById(id);
        return IssueMapper.toDTO(issueEntity);
    }

    //assign issue to user
    @PutMapping("/{issueId}/assign/{userId}")
    public IssueDTO assignIssueToUser(@PathVariable Long issueId, @PathVariable Long userId) {
        IssueEntity issueEntity = issueService.assignIssueToUser(issueId, userId);
        return IssueMapper.toDTO(issueEntity);
    }

    // Update Issue
    @PutMapping("/{id}")
    public IssueDTO updateIssue(@PathVariable Long id,
                                @RequestBody IssueEntity issue) {

        IssueEntity issueEntity = issueService.updateIssue(id, issue);
        return IssueMapper.toDTO(issueEntity);
    }

    @PatchMapping("/{issueId}/status")
    public IssueDTO changeIssueStatus(@PathVariable Long issueId, @RequestParam IssueStatus changedStatus) {

        IssueEntity issueEntity = issueService.changeIssueStatus(issueId, changedStatus);
        return IssueMapper.toDTO(issueEntity);
    }

    // Delete Issue
    @DeleteMapping("/{id}")
    public void deleteIssue(@PathVariable Long id) {
        issueService.deleteIssue(id);
    }

    @GetMapping("/get_filetered_issue")
    public List<IssueDTO> getFileteredIssue(@RequestBody FilterationRelatedRequestDTO filterationRelatedRequestDTO) {

    }

    //    TODO: We Need to make controller which can return us the fileterd data
    //    TODO: Currently we need filteration on the bases of 3 things.
    //    TODO: Status:array
    //     TODO: Created_at:Date
    //     TODO: assigned_to:array

    //    TODO How to choose requestBody vs requestParameter-> so as the arraylist can be bigger in length.
    //    TODO instead of polluting the parameter with this much length we should use request Body.
    //    TODO now we just need to ingest the request through request body and then we can do the
    //    TODO filteration on the bases of the request body and return the filtered data to the user.

}