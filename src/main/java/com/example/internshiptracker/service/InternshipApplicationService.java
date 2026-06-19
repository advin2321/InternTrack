package com.example.internshiptracker.service;

import com.example.internshiptracker.dto.ApplicationResponse;
import com.example.internshiptracker.dto.CreateApplicationRequest;
import com.example.internshiptracker.dto.UpdateApplicationRequest;
import com.example.internshiptracker.entity.ApplicationStatus;
import com.example.internshiptracker.entity.InternshipApplication;
import com.example.internshiptracker.exception.ResourceNotFoundException;
import com.example.internshiptracker.repository.InternshipApplicationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InternshipApplicationService {

    private final InternshipApplicationRepository repository;

    public InternshipApplicationService(InternshipApplicationRepository repository) {
        this.repository = repository;
    }

    public List<ApplicationResponse> getAllApplications() {
        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public ApplicationResponse getApplicationById(Long id) {
        InternshipApplication application = findApplication(id);
        return toResponse(application);
    }

    public List<ApplicationResponse> getApplicationsByStatus(ApplicationStatus status) {
        return repository.findByStatus(status)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<ApplicationResponse> searchByCompanyName(String companyName) {
        return repository.findByCompanyNameContainingIgnoreCase(companyName)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public ApplicationResponse createApplication(CreateApplicationRequest request) {
        InternshipApplication application = new InternshipApplication(
                request.getCompanyName(),
                request.getRole(),
                request.getPlatform(),
                request.getStatus(),
                request.getAppliedDate(),
                request.getNotes()
        );

        InternshipApplication savedApplication = repository.save(application);
        return toResponse(savedApplication);
    }

    public ApplicationResponse updateApplication(Long id, UpdateApplicationRequest request) {
        InternshipApplication application = findApplication(id);

        application.setCompanyName(request.getCompanyName());
        application.setRole(request.getRole());
        application.setPlatform(request.getPlatform());
        application.setStatus(request.getStatus());
        application.setAppliedDate(request.getAppliedDate());
        application.setNotes(request.getNotes());

        InternshipApplication updatedApplication = repository.save(application);
        return toResponse(updatedApplication);
    }

    public void deleteApplication(Long id) {
        InternshipApplication application = findApplication(id);
        repository.delete(application);
    }

    private InternshipApplication findApplication(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found with id: " + id));
    }

    private ApplicationResponse toResponse(InternshipApplication application) {
        return new ApplicationResponse(
                application.getId(),
                application.getCompanyName(),
                application.getRole(),
                application.getPlatform(),
                application.getStatus(),
                application.getAppliedDate(),
                application.getNotes(),
                application.getCreatedAt(),
                application.getUpdatedAt()
        );
    }
}
