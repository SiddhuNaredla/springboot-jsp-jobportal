package com.example.jobportal.repository;

import com.example.jobportal.model.JobPost;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
public class JobRepo {

    List<JobPost> jobs=new ArrayList<>(Arrays.asList(
                new JobPost(1,"java","looking for good developer",4,List.of("react","Machine Learning"))
            ));

    public List<JobPost>  getAllJobs()
    {
        return jobs;
    }

    public void addJob(JobPost jobPost){
        jobs.add(jobPost);
        System.out.println(jobs);
    }

}
