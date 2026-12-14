
package com.devconnect.DevConnect.dto.project;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ProjectResponse {

    private Long projectId;

    private String projectTitle;

    private String projectDescription;

    private List<String> skills = new ArrayList<>();

    private Long projectOwnerId;

    private String projectOwnerName;

    private List<ProjectSkillResponse> techStack =
            new ArrayList<>();

    private List<Long> memberDeveloperIds =
            new ArrayList<>();

    private LocalDateTime projectCreatedAt;

    private String gitHubUrl;

    public ProjectResponse() {}

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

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

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills == null
                ? new ArrayList<>()
                : new ArrayList<>(skills);
    }

    public Long getProjectOwnerId() {
        return projectOwnerId;
    }

    public void setProjectOwnerId(Long projectOwnerId) {
        this.projectOwnerId = projectOwnerId;
    }

    public String getProjectOwnerName() {
        return projectOwnerName;
    }

    public void setProjectOwnerName(String projectOwnerName) {
        this.projectOwnerName = projectOwnerName;
    }

    public List<ProjectSkillResponse> getTechStack() {
        return techStack;
    }

    public void setTechStack(List<ProjectSkillResponse> techStack) {
        this.techStack = techStack == null
                ? new ArrayList<>()
                : new ArrayList<>(techStack);
    }

    public List<Long> getMemberDeveloperIds() {
        return memberDeveloperIds;
    }

    public void setMemberDeveloperIds(List<Long> memberDeveloperIds) {
        this.memberDeveloperIds = memberDeveloperIds == null
                ? new ArrayList<>()
                : new ArrayList<>(memberDeveloperIds);
    }

    public LocalDateTime getProjectCreatedAt() {
        return projectCreatedAt;
    }

    public void setProjectCreatedAt(LocalDateTime projectCreatedAt) {
        this.projectCreatedAt = projectCreatedAt;
    }

    public String getGitHubUrl() {
        return gitHubUrl;
    }

    public void setGitHubUrl(String gitHubUrl) {
        this.gitHubUrl = gitHubUrl;
    }
}
