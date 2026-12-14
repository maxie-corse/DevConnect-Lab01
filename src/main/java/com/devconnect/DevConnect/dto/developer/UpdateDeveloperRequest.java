
package com.devconnect.DevConnect.dto.developer;

import jakarta.validation.constraints.*;
import java.util.ArrayList;
import java.util.List;

public class UpdateDeveloperRequest {

    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 100)
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    @Size(max = 100)
    private String email;

    @NotBlank(message = "Phone number is required")
    @Size(max = 255)
    private String phoneNumber;

    @NotBlank(message = "Bio is required")
    @Size(max = 1000)
    private String bio;

    private String city;

    @NotNull(message = "Years of experience is required")
    @PositiveOrZero
    @DecimalMax(value = "60.0")
    private Double yearsOfExperience;

    @Size(max = 255)
    private String githubUrl;

    @Size(max = 255)
    private String linkedInUrl;

    @NotNull(message = "Skill IDs must be provided")
    private List<Long> skillIds;

    public UpdateDeveloperRequest() {}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Double getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(Double yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }

    public String getGithubUrl() {
        return githubUrl;
    }

    public void setGithubUrl(String githubUrl) {
        this.githubUrl = githubUrl;
    }

    public String getLinkedInUrl() {
        return linkedInUrl;
    }

    public void setLinkedInUrl(String linkedInUrl) {
        this.linkedInUrl = linkedInUrl;
    }

    public List<Long> getSkillIds() {
        return skillIds;
    }

    public void setSkillIds(List<Long> skillIds) {
        this.skillIds = skillIds == null
                ? null
                : new ArrayList<>(skillIds);
    }
}
