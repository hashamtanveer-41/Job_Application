package org.hashlearning.job_applicationapp.repo;

import org.hashlearning.job_applicationapp.model.JobPost;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Repository
public class JobRepo {

    List<JobPost> job = new ArrayList<>(Arrays.asList(
            new JobPost(1, "Java Dev", "fdfa", 2, Collections.singletonList("Swift"))
    ));

    public List<JobPost> getAllJob() {
        return job;
    }

    public void addJob(JobPost jo){
        job.add(jo);
        System.out.println(job);
    }
}
