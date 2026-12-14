
package com.devconnect.DevConnect.dto.project;

import jakarta.validation.constraints.*;

import java.util.ArrayList;
import java.util.List;

public class PatchProjectRequest {

    @Size(min = 1, max = 255)
    private String projectTitle;

    @Size(min = 1, max = 5000)
    private String projectDescription;

    private Long ownerDeveloperId;

    @Size(max = 100)
    private List<@NotBlank @Size(max = 255) String> skills;

    @Size(max = 100)
    private List<Long> techStackIds;

    @Size(max = 255)
    private String gitHubUrl;

    public PatchProjectRequest() {}

    public String getProjectTitle() {
        return projectTitle;
    }

    public void setProjectTitle(String projectTitle) {
        this.projectTitle = projectTitle;
    }

    public String getProjectDescription() {
        return projectDescription;
    }

    public void setProjectDescription(String projectDescription) {
        this.projectDescription = projectDescription;
    }

    public Long getOwnerDeveloperId() {
        return ownerDeveloperId;
    }

    public void setOwnerDeveloperId(Long ownerDeveloperId) {
        this.ownerDeveloperId = ownerDeveloperId;
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills == null
                ? null
                : new ArrayList<>(skills);
    }

    public List<Long> getTechStackIds() {
        return techStackIds;
    }

    public void setTechStackIds(List<Long> techStackIds) {
        this.techStackIds = techStackIds == null
                ? null
                : new ArrayList<>(techStackIds);
    }

    public String getGitHubUrl() {
        return gitHubUrl;
    }

    public void setGitHubUrl(String gitHubUrl) {
        this.gitHubUrl = gitHubUrl;
    }
}
