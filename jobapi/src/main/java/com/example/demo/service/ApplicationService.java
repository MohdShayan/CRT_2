package com.example.demo.service;



import com.example.demo.dto.ApplicationRequestDTO;
import com.example.demo.entity.Application;
import com.example.demo.entity.Job;
import com.example.demo.repository.ApplicationRepository;
import com.example.demo.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private JobRepository jobRepository;

    public ResponseEntity<?> apply(ApplicationRequestDTO dto) {

        // prevent duplicate application
        if (applicationRepository.existsByStudentIdAndJobId(dto.getStudentId(), dto.getJobId())) {
            return ResponseEntity.badRequest().body("Already applied for this job");
        }

        Job job = jobRepository.findById(dto.getJobId())
                .orElseThrow(() -> new RuntimeException("Job not found"));

        Application application = new Application();
        application.setStudentId(dto.getStudentId());
        application.setJob(job);
        application.setApplicationDate(LocalDate.now());
        application.setStatus("APPLIED");

        applicationRepository.save(application);

        return ResponseEntity.ok("Application submitted successfully");
    }

    public List<Application> getAllApplications() {
        return applicationRepository.findAll();
    }
}
