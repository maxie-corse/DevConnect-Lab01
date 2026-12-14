
package com.devconnect.DevConnect.dto.project;

import jakarta.validation.constraints.*;

import java.util.ArrayList;
import java.util.List;

public class UpdateProjectRequest {

    @NotBlank(message = "Project title is required")
    @Size(max = 255)
    private String projectTitle;

    @NotBlank(message = "Project description is required")
    @Size(max = 5000)
    private String projectDescription;

    @NotNull(message = "Project owner ID is required")
    private Long ownerDeveloperId;

    @NotNull(message = "Skills must be provided")
    @Size(max = 100)
    private List<@NotBlank @Size(max = 255) String> skills;

    @NotNull(message = "Tech stack IDs must be provided")
    @Size(max = 100)
    private List<Long> techStackIds;

    @Size(max = 255)
    private String gitHubUrl;

    public UpdateProjectRequest() {}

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
