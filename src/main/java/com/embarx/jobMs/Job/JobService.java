package com.embarx.jobMs.Job;

import com.embarx.jobMs.Job.DTO.JobCompanyWithDTO;

import java.util.List;

public interface JobService {
    List<JobCompanyWithDTO> findAllJob();
    void createJob(Job job);

    Job getJobById(Long id);

    boolean deleteById(Long id);

    boolean updateJobById(Long id, Job upatedJob);
}
