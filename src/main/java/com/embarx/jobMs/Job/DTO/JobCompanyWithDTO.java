package com.embarx.jobMs.Job.DTO;

import com.embarx.jobMs.Job.Job;
import com.embarx.jobMs.Job.external.Company;

public class JobCompanyWithDTO {

    private Job job;

    private Company company;

    public Job getJob() {
        return job;
    }

    public void setJob(Job job) {
        this.job = job;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

}
