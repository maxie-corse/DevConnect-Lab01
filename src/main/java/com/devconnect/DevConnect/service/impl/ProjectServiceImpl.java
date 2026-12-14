
package com.devconnect.DevConnect.service.impl;

import com.devconnect.DevConnect.dto.project.CreateProjectRequest;
import com.devconnect.DevConnect.dto.project.UpdateProjectRequest;
import com.devconnect.DevConnect.dto.project.PatchProjectRequest;
import com.devconnect.DevConnect.dto.project.ProjectResponse;
import com.devconnect.DevConnect.dto.project.ProjectSkillResponse;

import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.model.ProjectMember;
import com.devconnect.DevConnect.model.Skill;

import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.ProjectRepository;
import com.devconnect.DevConnect.repository.SkillRepository;

import com.devconnect.DevConnect.service.ProjectService;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final DeveloperRepository developerRepository;
    private final SkillRepository skillRepository;

    public ProjectServiceImpl(
            ProjectRepository projectRepository,
            DeveloperRepository developerRepository,
            SkillRepository skillRepository
    ) {
        this.projectRepository = projectRepository;
        this.developerRepository = developerRepository;
        this.skillRepository = skillRepository;
    }

    // 1. Retrieve all projects
    @Override
    @Transactional(readOnly = true)
    public List<ProjectResponse> getAllProjects() {

        return projectRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    // 2. Retrieve a project by ID
    @Override
    @Transactional(readOnly = true)
    public java.util.Optional<ProjectResponse> getProjectById(
            Long projectId
    ) {

        return projectRepository.findById(projectId)
                .map(this::convertToResponse);
    }

    // 3. Search projects by skill
    @Override
    @Transactional(readOnly = true)
    public List<ProjectResponse> getProjectBySkill(String skill) {

        return projectRepository.getProjectBySkill(skill)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    // 4. Get projects associated with a developer
    @Override
    @Transactional(readOnly = true)
    public List<ProjectResponse> getProjectByDeveloperId(
            Long developerId
    ) {

        if (!developerRepository.existsById(developerId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Developer not found with ID: " + developerId
            );
        }

        return projectRepository.getProjectByDeveloperId(developerId)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    // 5. Create a project
    @Override
    @Transactional
    public ProjectResponse createProject(CreateProjectRequest request) {

        Developer owner = getDeveloperOrThrow(
                request.getOwnerDeveloperId()
        );

        Project project = new Project();

        project.setProjectTitle(request.getProjectTitle());
        project.setProjectDescription(
                request.getProjectDescription()
        );

        project.setProjectOwner(owner);

        project.setSkills(
                normalizeProjectSkills(request.getSkills())
        );

        project.setTechStack(
                resolveTechStack(request.getTechStackIds())
        );

        project.setGitHubUrl(request.getGitHubUrl());

        Project savedProject = projectRepository.save(project);

        return convertToResponse(savedProject);
    }

    // 6. Full update (PUT)
    @Override
    @Transactional
    public ProjectResponse replaceProject(
            Long projectId,
            UpdateProjectRequest request
    ) {

        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Project not found with ID: " + projectId
                ));

        if (request.getSkills() == null
                || request.getTechStackIds() == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Skills and tech-stack IDs must be provided"
            );
        }

        Developer owner = getDeveloperOrThrow(
                request.getOwnerDeveloperId()
        );

        project.setProjectTitle(request.getProjectTitle());

        project.setProjectDescription(
                request.getProjectDescription()
        );

        project.setProjectOwner(owner);

        project.setSkills(
                normalizeProjectSkills(request.getSkills())
        );

        project.setTechStack(
                resolveTechStack(request.getTechStackIds())
        );

        project.setGitHubUrl(request.getGitHubUrl());

        Project savedProject = projectRepository.save(project);

        return convertToResponse(savedProject);
    }

    // 7. Partial update (PATCH)
    @Override
    @Transactional
    public ProjectResponse updateProject(
            Long projectId,
            PatchProjectRequest request
    ) {

        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Project not found with ID: " + projectId
                ));

        // Update title only if supplied
        if (request.getProjectTitle() != null) {

            if (request.getProjectTitle().isBlank()) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Project title cannot be blank"
                );
            }

            project.setProjectTitle(request.getProjectTitle());
        }

        // Update description only if supplied
        if (request.getProjectDescription() != null) {

            if (request.getProjectDescription().isBlank()) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Project description cannot be blank"
                );
            }

            project.setProjectDescription(
                    request.getProjectDescription()
            );
        }

        // Update owner only if supplied
        if (request.getOwnerDeveloperId() != null) {

            Developer owner = getDeveloperOrThrow(
                    request.getOwnerDeveloperId()
            );

            project.setProjectOwner(owner);
        }

        // Null means unchanged; empty list clears skills
        if (request.getSkills() != null) {

            project.setSkills(
                    normalizeProjectSkills(request.getSkills())
            );
        }

        // Null means unchanged; empty list clears tech stack
        if (request.getTechStackIds() != null) {

            project.setTechStack(
                    resolveTechStack(request.getTechStackIds())
            );
        }

        if (request.getGitHubUrl() != null) {
            project.setGitHubUrl(request.getGitHubUrl());
        }

        Project savedProject = projectRepository.save(project);

        return convertToResponse(savedProject);
    }

    // Helper 1: Retrieve developer or throw 404
    private Developer getDeveloperOrThrow(Long developerId) {

        if (developerId == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Project owner ID is required"
            );
        }

        return developerRepository.findById(developerId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Developer not found with ID: " + developerId
                ));
    }

    // Helper 2: Resolve tech-stack Skill IDs
    private List<Skill> resolveTechStack(List<Long> skillIds) {

        if (skillIds == null || skillIds.isEmpty()) {
            return new ArrayList<>();
        }

        if (skillIds.stream().anyMatch(Objects::isNull)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Tech-stack IDs cannot contain null values"
            );
        }

        // Remove duplicate IDs while preserving order
        List<Long> uniqueIds =
                new ArrayList<>(new LinkedHashSet<>(skillIds));

        List<Skill> skills =
                skillRepository.findAllById(uniqueIds);

        if (skills.size() != uniqueIds.size()) {

            Set<Long> foundIds = skills.stream()
                    .map(Skill::getId)
                    .collect(Collectors.toSet());

            List<Long> missingIds = uniqueIds.stream()
                    .filter(id -> !foundIds.contains(id))
                    .collect(Collectors.toList());

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid tech-stack skill IDs: " + missingIds
            );
        }

        return skills;
    }

    // Helper 3: Clean project skill strings
    private List<String> normalizeProjectSkills(List<String> skills) {

        if (skills == null || skills.isEmpty()) {
            return new ArrayList<>();
        }

        if (skills.stream().anyMatch(Objects::isNull)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Project skills cannot contain null values"
            );
        }

        LinkedHashSet<String> uniqueSkills = new LinkedHashSet<>();

        for (String skill : skills) {

            if (skill.isBlank()) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Project skills cannot contain blank values"
                );
            }

            uniqueSkills.add(skill.trim());
        }

        return new ArrayList<>(uniqueSkills);
    }

    // Helper 4: Convert Project entity into ProjectResponse DTO
    private ProjectResponse convertToResponse(Project project) {

        ProjectResponse response = new ProjectResponse();

        response.setProjectId(project.getProjectId());

        response.setProjectTitle(project.getProjectTitle());

        response.setProjectDescription(
                project.getProjectDescription()
        );

        response.setSkills(project.getSkills());

        response.setProjectCreatedAt(
                project.getProjectCreatedAt()
        );

        response.setGitHubUrl(project.getGitHubUrl());

        // Owner summary
        if (project.getProjectOwner() != null) {

            response.setProjectOwnerId(
                    project.getProjectOwner().getId()
            );

            response.setProjectOwnerName(
                    project.getProjectOwner().getName()
            );
        }

        // Tech-stack summary DTOs
        List<ProjectSkillResponse> techStackResponses =
                new ArrayList<>();

        if (project.getTechStack() != null) {

            for (Skill skill : project.getTechStack()) {

                techStackResponses.add(
                        new ProjectSkillResponse(
                                skill.getId(),
                                skill.getName(),
                                skill.getCategory()
                        )
                );
            }
        }

        response.setTechStack(techStackResponses);

        // Member developer IDs
        LinkedHashSet<Long> memberIds = new LinkedHashSet<>();

        if (project.getMembers() != null) {

            for (ProjectMember member : project.getMembers()) {

                if (member.getDeveloper() != null) {

                    memberIds.add(
                            member.getDeveloper().getId()
                    );
                }
            }
        }

        response.setMemberDeveloperIds(
                new ArrayList<>(memberIds)
        );

        return response;
    }
}
