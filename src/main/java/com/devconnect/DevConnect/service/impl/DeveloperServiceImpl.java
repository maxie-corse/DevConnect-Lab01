package com.devconnect.DevConnect.service.impl;

import com.devconnect.DevConnect.dto.developer.CreateDeveloperRequest;
import com.devconnect.DevConnect.dto.developer.UpdateDeveloperRequest;
import com.devconnect.DevConnect.dto.developer.PatchDeveloperRequest;
import com.devconnect.DevConnect.dto.developer.DeveloperResponse;
import com.devconnect.DevConnect.dto.developer.SkillResponse;

import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Skill;

import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.SkillRepository;

import com.devconnect.DevConnect.service.DeveloperService;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class DeveloperServiceImpl implements DeveloperService {

    private final DeveloperRepository developerRepository;
    private final SkillRepository skillRepository;

    public DeveloperServiceImpl(DeveloperRepository developerRepository, SkillRepository skillRepository) {
        this.developerRepository = developerRepository;
        this.skillRepository = skillRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<DeveloperResponse> getAllDevelopers() {
        return developerRepository.findAll().stream().map(this::convertToResponse).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DeveloperResponse> getDeveloperById(Long id) {
        return developerRepository.findById(id).map(this::convertToResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DeveloperResponse> getDeveloperBySkill(String skill) {
        return developerRepository.getDeveloperBySkill(skill).stream().map(this::convertToResponse).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public DeveloperResponse createDeveloper(CreateDeveloperRequest request) {

        checkForDuplicateDetails(
                request.getEmail(),
                request.getPhoneNumber(),
                null
        );

        Developer developer = new Developer(
                request.getName(),
                request.getEmail(),
                request.getPhoneNumber()
        );

        developer.setBio(request.getBio());
        developer.setCity(request.getCity());
        developer.setYearsOfExperience(request.getYearsOfExperience());
        developer.setGithubInURL(request.getGithubUrl());
        developer.setLinkedInURL(request.getLinkedInUrl());

        developer.setSkills(resolveSkills(request.getSkillIds()));

        Developer savedDeveloper = developerRepository.save(developer);

        return convertToResponse(savedDeveloper);
    }

    @Override
    @Transactional
    public DeveloperResponse replaceDeveloper(Long id, UpdateDeveloperRequest request) {
        Developer developer = developerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Developer not found with ID: " + id
                ));

        if (request.getSkillIds() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Skill IDs must be provided for a full update"
            );
        }

        checkForDuplicateDetails(
                request.getEmail(),
                request.getPhoneNumber(),
                id
        );

        developer.setName(request.getName());
        developer.setEmail(request.getEmail());
        developer.setPhoneNumber(request.getPhoneNumber());
        developer.setBio(request.getBio());
        developer.setCity(request.getCity());
        developer.setYearsOfExperience(request.getYearsOfExperience());
        developer.setGithubInURL(request.getGithubUrl());
        developer.setLinkedInURL(request.getLinkedInUrl());

        developer.setSkills(resolveSkills(request.getSkillIds()));

        Developer savedDeveloper = developerRepository.save(developer);

        return convertToResponse(savedDeveloper);
    }

    @Override
    @Transactional
    public DeveloperResponse updateDeveloper(Long id, PatchDeveloperRequest request) {
        Developer developer = developerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Developer not found with ID: " + id
                ));

        // Validate supplied text fields
        checkNotBlankIfProvided(request.getName(), "Name");
        checkNotBlankIfProvided(request.getEmail(), "Email");
        checkNotBlankIfProvided(request.getPhoneNumber(), "Phone number");
        checkNotBlankIfProvided(request.getBio(), "Bio");

        // Check uniqueness while preserving the current developer
        String email = request.getEmail() != null
                ? request.getEmail()
                : developer.getEmail();

        String phoneNumber = request.getPhoneNumber() != null
                ? request.getPhoneNumber()
                : developer.getPhoneNumber();

        checkForDuplicateDetails(email, phoneNumber, id);

        // Update only fields that were supplied
        if (request.getName() != null) {
            developer.setName(request.getName());
        }

        if (request.getEmail() != null) {
            developer.setEmail(request.getEmail());
        }

        if (request.getPhoneNumber() != null) {
            developer.setPhoneNumber(request.getPhoneNumber());
        }

        if (request.getBio() != null) {
            developer.setBio(request.getBio());
        }

        if (request.getCity() != null) {
            developer.setCity(request.getCity());
        }

        if (request.getYearsOfExperience() != null) {
            developer.setYearsOfExperience(
                    request.getYearsOfExperience()
            );
        }

        if (request.getGithubUrl() != null) {
            developer.setGithubInURL(request.getGithubUrl());
        }

        if (request.getLinkedInUrl() != null) {
            developer.setLinkedInURL(request.getLinkedInUrl());
        }

        // Null means unchanged; an empty list clears all skills
        if (request.getSkillIds() != null) {
            developer.setSkills(resolveSkills(request.getSkillIds()));
        }

        Developer savedDeveloper = developerRepository.save(developer);

        return convertToResponse(savedDeveloper);

    }


    private void checkForDuplicateDetails(String email, String phoneNumber, Long currentDeveloperId) {

        Optional<Developer> existingEmail =
                developerRepository.findByEmail(email);

        if (existingEmail.isPresent()
                && !Objects.equals(
                        existingEmail.get().getId(),
                        currentDeveloperId
                )) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "A developer with this email already exists"
            );
        }

        Optional<Developer> existingPhone =
                developerRepository.findByPhoneNumber(phoneNumber);

        if (existingPhone.isPresent()
                && !Objects.equals(
                        existingPhone.get().getId(),
                        currentDeveloperId
                )) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "A developer with this phone number already exists"
            );
        }
    }

    private List<Skill> resolveSkills(List<Long> skillIds) {

        if (skillIds == null || skillIds.isEmpty()) {
            return new ArrayList<>();
        }

        if (skillIds.stream().anyMatch(Objects::isNull)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Skill IDs cannot contain null values"
            );
        }

        // Remove duplicate IDs while preserving their order
        List<Long> uniqueIds =
                new ArrayList<>(new LinkedHashSet<>(skillIds));

        List<Skill> skills =
                skillRepository.findAllById(uniqueIds);

        if (skills.size() != uniqueIds.size()) {

            Set<Long> foundIds = skills.stream()
                    .map(Skill::getId)
                    .collect(Collectors.toSet());

            List<Long> missingIds = uniqueIds.stream()
                    .filter(skillId -> !foundIds.contains(skillId))
                    .collect(Collectors.toList());

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid skill IDs: " + missingIds
            );
        }

        return skills;
    }

    private void checkNotBlankIfProvided(String value, String fieldName) {
        if (value != null && value.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    fieldName + " cannot be blank"
            );
        }
    }

    private DeveloperResponse convertToResponse(Developer developer) {

        DeveloperResponse response = new DeveloperResponse();

        response.setId(developer.getId());
        response.setName(developer.getName());
        response.setEmail(developer.getEmail());
        response.setPhoneNumber(developer.getPhoneNumber());
        response.setBio(developer.getBio());
        response.setCity(developer.getCity());
        response.setYearsOfExperience(
                developer.getYearsOfExperience()
        );
        response.setGithubUrl(developer.getGithubInURL());
        response.setLinkedInUrl(developer.getLinkedInURL());
        response.setCreatedAt(developer.getCreatedAt());
        response.setUpdatedAt(developer.getUpdatedAt());

        List<SkillResponse> skillResponses = new ArrayList<>();

        if (developer.getSkills() != null) {

            for (Skill skill : developer.getSkills()) {

                skillResponses.add(
                        new SkillResponse(
                                skill.getId(),
                                skill.getName(),
                                skill.getCategory()
                        )
                );
            }
        }

        response.setSkills(skillResponses);

        return response;
    }

    // public Developer updateDeveloperName(Long id, String name) {

    // }

    // public Developer updateDeveloperEmail(Long id, String email) {

    // }

}
