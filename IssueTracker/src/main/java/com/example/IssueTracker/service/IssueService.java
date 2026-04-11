package com.example.IssueTracker.service;

import com.example.IssueTracker.dto.FilterationRelatedRequestDTO;
import com.example.IssueTracker.dto.IssueDTO;
import com.example.IssueTracker.entity.IssueEntity;
import com.example.IssueTracker.entity.UserEntity;
import com.example.IssueTracker.enums.IssueStatus;
import com.example.IssueTracker.repository.IssueRepository;
import com.example.IssueTracker.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static java.util.stream.Nodes.collect;
import static org.hibernate.internal.util.collections.ArrayHelper.forEach;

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
    public IssueDTO createIssue(IssueEntity issue) {
        final IssueEntity issueEntity= issueRepository.save(issue);
        final IssueDTO issueDTO = new IssueDTO();
        issueDTO.setId(issueEntity.getId());
        issueDTO.setIssuetitle(issueEntity.getIssuetitle());
        issueDTO.setIssuedescription(issueEntity.getIssuedescription());
        issueDTO.setIssueStatus(issueEntity.getIssueStatus());
        issueDTO.setPriority(issueEntity.getPriority());
        return issueDTO;
    }
    

    // Get All Issues
    public List<IssueDTO> getAllIssues() {
        final List<IssueEntity> issueEntityList= issueRepository.findAll();
        List<IssueDTO> issueDTOList = new ArrayList<>();
        for(IssueEntity issueEntity: issueEntityList)
        {
            IssueDTO issueDTO = new IssueDTO();
            issueDTO.setId(issueEntity.getId());
            issueDTO.setIssuetitle(issueEntity.getIssuetitle());
            issueDTO.setIssuedescription(issueEntity.getIssuedescription());
            issueDTO.setIssueStatus(issueEntity.getIssueStatus());
            issueDTO.setPriority(issueEntity.getPriority());
            issueDTOList.add(issueDTO);
        }
        return issueDTOList;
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

    public List<IssueDTO> getFileterdData(final FilterationRelatedRequestDTO filterationRelatedRequestDTO){
        List<UserEntity> userEntities=userRepository.findAllByEmail((filterationRelatedRequestDTO.getAssignedUserList());
        List<IssueEntity> issueEntities=issueRepository.findIssueEntitiesByCreatedAtAndIssueStatusInAndAssignedToIn(
                filterationRelatedRequestDTO.getCreatedAt(),
                filterationRelatedRequestDTO.getIssueStatusList(),
                userEntities
        );
        return issueEntities.stream().map(this::toDto).collect(Collectors.toList());
    }
    
    private IssueDTO toDto(IssueEntity issueEntity) {
        IssueDTO issueDTO = new IssueDTO();
        issueDTO.setId(issueEntity.getId());
        issueDTO.setIssuetitle(issueEntity.getIssuetitle());
        issueDTO.setIssuedescription(issueEntity.getIssuedescription());
        issueDTO.setIssueStatus(issueEntity.getIssueStatus());
        issueDTO.setPriority(issueEntity.getPriority());
        return issueDTO;
    }
}