package com.sahana.job_application_tracker.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;;

@Entity
@Data
@Table (name = "job_applications")

public class JobApp {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private long id;
   
    private String company;
    private String role;
    private String status;
    private LocalDate dateApplied;
    private String notes;
}
