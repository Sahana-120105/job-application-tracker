package com.sahana.job_application_tracker.repository;

import  com.sahana.job_application_tracker.model.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobAppRepo extends JpaRepository<JobApp, Long>{

    
}