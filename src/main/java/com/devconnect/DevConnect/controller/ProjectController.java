
package com.devconnect.DevConnect.controller;

import com.devconnect.DevConnect.dto.project.CreateProjectRequest;
import com.devconnect.DevConnect.dto.project.UpdateProjectRequest;
import com.devconnect.DevConnect.dto.project.PatchProjectRequest;
import com.devconnect.DevConnect.dto.project.ProjectResponse;

import com.devconnect.DevConnect.service.ProjectService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    // 1. Get all projects
    @GetMapping
    public ResponseEntity<List<ProjectResponse>> getAllProjects() {

        return ResponseEntity.ok(
                projectService.getAllProjects()
        );
    }

    // 2. Get project by ID
    @GetMapping("/{projectId}")
    public ResponseEntity<ProjectResponse> getProjectById(
            @PathVariable Long projectId
    ) {

        return projectService.getProjectById(projectId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // 3. Search projects by skill
    @GetMapping("/search")
    public ResponseEntity<List<ProjectResponse>> getProjectBySkill(
            @RequestParam String skill
    ) {

        return ResponseEntity.ok(
                projectService.getProjectBySkill(skill)
        );
    }

    // 4. Get projects associated with a developer
    @GetMapping("/developer/{developerId}")
    public ResponseEntity<List<ProjectResponse>> getProjectByDeveloperId(
            @PathVariable Long developerId
    ) {

        return ResponseEntity.ok(
                projectService.getProjectByDeveloperId(developerId)
        );
    }

    // 5. Create a project
    @PostMapping
    public ResponseEntity<ProjectResponse> createProject(
            @Valid @RequestBody CreateProjectRequest request
    ) {

        ProjectResponse newProject =
                projectService.createProject(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(newProject);
    }

    // 6. Full update (PUT)
    @PutMapping("/{projectId}")
    public ResponseEntity<ProjectResponse> replaceProject(
            @PathVariable Long projectId,
            @Valid @RequestBody UpdateProjectRequest request
    ) {

        ProjectResponse updatedProject =
                projectService.replaceProject(projectId, request);

        return ResponseEntity.ok(updatedProject);
    }

    // 7. Partial update (PATCH)
    @PatchMapping("/{projectId}")
    public ResponseEntity<ProjectResponse> updateProject(
            @PathVariable Long projectId,
            @Valid @RequestBody PatchProjectRequest request
    ) {

        ProjectResponse updatedProject =
                projectService.updateProject(projectId, request);

        return ResponseEntity.ok(updatedProject);
    }
}
