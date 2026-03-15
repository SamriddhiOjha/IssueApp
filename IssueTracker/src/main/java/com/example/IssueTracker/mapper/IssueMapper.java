package com.example.IssueTracker.mapper;

import com.example.IssueTracker.dto.IssueDTO;
import com.example.IssueTracker.entity.IssueEntity;

import java.util.ArrayList;
import java.util.List;

public class IssueMapper {

    public static List<IssueDTO> toGDTO(List<IssueEntity> issues) {

        List<IssueDTO> dto = new ArrayList<>();

        for (IssueEntity issue : issues) {
            IssueDTO issueDTO = new IssueDTO();

            issueDTO.setId(issue.getId());
            issueDTO.setIssueStatus(issue.getIssueStatus());
            issueDTO.setIssuetitle(issue.getIssuetitle());
            issueDTO.setPriority(issue.getPriority());
            issueDTO.setIssuedescription(issue.getIssuedescription());
            issueDTO.setReportedByUserId(issue.getReportedBy().getId());
            issueDTO.setAssignedToUserId(issue.getAssignedTo().getId());
        }
        return dto;
    }
    public static IssueDTO toDTO(IssueEntity issue)
    {
        IssueDTO dto = new IssueDTO();

        dto.setId(issue.getId());
        dto.setIssueStatus(issue.getIssueStatus());
        dto.setIssuetitle(issue.getIssuetitle());
        dto.setPriority(issue.getPriority());
        dto.setIssuedescription(issue.getIssuedescription());
        dto.setAssignedToUserId(issue.getAssignedTo().getId());
        dto.setReportedByUserId(issue.getReportedBy().getId());

        return dto;

    }
}
