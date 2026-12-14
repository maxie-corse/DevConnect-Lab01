
package com.devconnect.DevConnect.repository;

import com.devconnect.DevConnect.model.Project;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectRepository
        extends JpaRepository<Project, Long> {

    // Search projects by project skill or tech-stack skill name
    @Query("""
        SELECT DISTINCT p
        FROM Project p
        LEFT JOIN p.skills projectSkill
        LEFT JOIN p.techStack techSkill
        WHERE LOWER(projectSkill) = LOWER(:skill)
           OR LOWER(techSkill.name) = LOWER(:skill)
        """)
    List<Project> getProjectBySkill(
            @Param("skill") String skill
    );

    // Find projects owned by OR joined by a particular developer
    @Query("""
        SELECT DISTINCT p
        FROM Project p
        LEFT JOIN p.members pm
        WHERE p.projectOwner.id = :developerId
           OR pm.developer.id = :developerId
        """)
    List<Project> getProjectByDeveloperId(
            @Param("developerId") Long developerId
    );
}
