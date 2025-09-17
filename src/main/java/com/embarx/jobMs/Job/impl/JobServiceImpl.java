package com.embarx.jobMs.Job.impl;

import com.embarx.jobMs.Job.DTO.JobCompanyWithDTO;
import com.embarx.jobMs.Job.Job;
import com.embarx.jobMs.Job.JobRepository;
import com.embarx.jobMs.Job.JobService;
import com.embarx.jobMs.Job.external.Company;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class JobServiceImpl implements JobService {
    //private List<Job> jobs= new ArrayList<>();

    JobRepository jobRepository;

    @Autowired
    RestTemplate restTemplate;

    public JobServiceImpl(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    //private static long currentId = 1l;
    @Override
    public List<JobCompanyWithDTO> findAllJob() {
        List<Job> jobs = jobRepository.findAll();
        List<JobCompanyWithDTO> jobCompanyWithDTOs = new ArrayList<>();

        return jobs.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    private JobCompanyWithDTO convertToDTO(Job job){
            JobCompanyWithDTO jobCompanyWithDTO = new JobCompanyWithDTO();
            jobCompanyWithDTO.setJob(job);
            //RestTemplate restTemplate = new RestTemplate();
            Company company = restTemplate.getForObject("http://COMPANYMS:8082/companies/"+job.getCompanyId(), Company.class);
            jobCompanyWithDTO.setCompany(company);
            return jobCompanyWithDTO;
    }

    @Override
    public void createJob(Job job) {
        //job.setId(currentId++);
        jobRepository.save(job);
    }

    @Override
    public Job getJobById(Long id) {
        return jobRepository.findById(id).orElse(null);
    }

    @Override
    public boolean deleteById(Long id) {
        try {
            jobRepository.deleteById(id);
            return true;
        } catch (Exception e){
            return false;
        }
    }

    @Override
    public boolean updateJobById(Long id, Job upatedJob) {
        Optional<Job> jobOptional = jobRepository.findById(id);
            if (jobOptional.isPresent()){
                Job job = jobOptional.get();
                job.setTitle(upatedJob.getTitle());
                job.setDescription(upatedJob.getDescription());
                job.setMinSalary(upatedJob.getMinSalary());
                job.setMaxSalary(upatedJob.getMaxSalary());
                job.setLocation(upatedJob.getLocation());
                jobRepository.save(job);
                return true;
            }
        return false;
    }
}
