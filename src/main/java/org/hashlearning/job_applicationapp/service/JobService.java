package org.hashlearning.job_applicationapp.service;

import org.hashlearning.job_applicationapp.model.JobPost;
import org.hashlearning.job_applicationapp.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    @Autowired
    private JobRepo jr;
    public void addJob(JobPost post){
        jr.addJob(post);
    }

    public List<JobPost> getAllJobs(){
        return jr.getAllJob();
    }
}
