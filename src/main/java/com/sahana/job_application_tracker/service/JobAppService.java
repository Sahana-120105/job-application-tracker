package com.sahana.job_application_tracker.service;

import com.sahana.job_application_tracker.model.JobApp;
import com.sahana.job_application_tracker.repository.JobAppRepo;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class JobAppService{
    private final JobAppRepo repo;
    
    public JobAppService(JobAppRepo repo){
        this.repo = repo;
    }

    public JobApp save(JobApp app){
        return repo.save(app);
    }

    public List<JobApp>getAll(){
        return repo.findAll();
    }

    public void delete(Long id){
        repo.deleteById(id);
    }
}