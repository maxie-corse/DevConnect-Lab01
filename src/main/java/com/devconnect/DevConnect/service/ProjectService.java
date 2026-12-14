
package com.devconnect.DevConnect.service;

import com.devconnect.DevConnect.dto.project.CreateProjectRequest;
import com.devconnect.DevConnect.dto.project.UpdateProjectRequest;
import com.devconnect.DevConnect.dto.project.PatchProjectRequest;
import com.devconnect.DevConnect.dto.project.ProjectResponse;

import java.util.List;
import java.util.Optional;

public interface ProjectService {

    // Retrieve all projects
    List<ProjectResponse> getAllProjects();

    // Retrieve one project by ID
    Optional<ProjectResponse> getProjectById(Long projectId);

    // Search projects by skill
    List<ProjectResponse> getProjectBySkill(String skill);

    // Retrieve projects associated with a developer
    List<ProjectResponse> getProjectByDeveloperId(Long developerId);

    // Create a project
    ProjectResponse createProject(CreateProjectRequest request);

    // Full update (PUT)
    ProjectResponse replaceProject(
            Long projectId,
            UpdateProjectRequest request
    );

    // Partial update (PATCH)
    ProjectResponse updateProject(
            Long projectId,
            PatchProjectRequest request
    );
}
