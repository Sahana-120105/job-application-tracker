package com.sahana.job_application_tracker.controller;


import com.sahana.job_application_tracker.model.JobApp;
import com.sahana.job_application_tracker.service.JobAppService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/applications")
@CrossOrigin(origins = "*")

public class JobAppController {
    private final JobAppService service;

    public JobAppController(JobAppService service){
        this.service = service;
    }

    @GetMapping
    public List<JobApp>getAll(){
        return service.getAll();
    }

    @PostMapping
    public ResponseEntity<JobApp> create(@RequestBody JobApp app){
        return ResponseEntity.ok(service.save(app));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
