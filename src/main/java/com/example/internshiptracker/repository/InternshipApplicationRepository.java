package com.example.internshiptracker.repository;

import com.example.internshiptracker.entity.ApplicationStatus;
import com.example.internshiptracker.entity.InternshipApplication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InternshipApplicationRepository extends JpaRepository<InternshipApplication, Long> {
    List<InternshipApplication> findByStatus(ApplicationStatus status);
    List<InternshipApplication> findByCompanyNameContainingIgnoreCase(String companyName);
}
