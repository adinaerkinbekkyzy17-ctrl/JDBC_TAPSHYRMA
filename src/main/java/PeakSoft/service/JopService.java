package PeakSoft.service;

import PeakSoft.models.Job;

import java.util.List;

public interface JopService {
    void createJobTable();
    void addJob(Job job);
    Job getJobById(Long jobId);
    List<Job> sortByExperience(String ascOrDesc);
    Job getJobByEmployeeId(Long employeeId);
    void deleteDescriptionColumn();


}
