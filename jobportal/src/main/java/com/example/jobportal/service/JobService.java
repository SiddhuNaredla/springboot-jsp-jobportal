package com.example.jobportal.service;

import com.example.jobportal.model.JobPost;
import com.example.jobportal.repository.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    @Autowired
    private JobRepo jobRepo;

    public void addJob(JobPost jobPost){
            jobRepo.addJob(jobPost);
    }

    public List<JobPost> getalljobs(){
        return jobRepo.getAllJobs();
    }

}
