package com.example.jobportal;


import com.example.jobportal.model.JobPost;
import com.example.jobportal.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
public class JobController {
    @Autowired
    private JobService  jobService;

    @RequestMapping({"/","home"})
    public String home(){
        return "home";
    }

    @GetMapping("/addjob")
    public String addjob(){
        return "addjob";
    }

    @PostMapping("/handleForm")
    public String handleForm(JobPost jobpost){
        jobService.addJob(jobpost);
        return "success";
    }

    @GetMapping("viewalljobs")
    public String viewAllJobs(Model m){
        List<JobPost> jobs= jobService.getalljobs();
        m.addAttribute("jobPosts",jobs);
        return "viewalljobs";
    }

}
