package PeakSoft.service.serviceImpl;

import PeakSoft.dao.JopDao;
import PeakSoft.dao.daoImpl.JopDaoImpl;
import PeakSoft.models.Job;
import PeakSoft.service.JopService;

import java.util.List;

public class jopServiceImpl implements JopService {
    private final JopDao jopDao=new JopDaoImpl();

    @Override
    public void createJobTable() {
        jopDao.createJobTable();
    }

    @Override
    public void addJob(Job job) {


        if (job.getExperience() <= 0) {
            throw new RuntimeException("Experience must be greater than 0");
        }

        if (!job.getPosition().equals("Mentor")
                && !job.getPosition().equals("Management")
                && !job.getPosition().equals("Instructor")) {
            throw new RuntimeException("Invalid position");
        }

        if (!job.getProfession().equals("Java")
                && !job.getProfession().equals("JavaScript")) {
            throw new RuntimeException("Invalid profession");
        }

        jopDao.addJob(job);
    }

    @Override
    public Job getJobById(Long jobId) {
        return jopDao.getJobById(jobId);
    }

    @Override
    public List<Job> sortByExperience(String ascOrDesc) {

        if (!ascOrDesc.equalsIgnoreCase("ASC")
                && !ascOrDesc.equalsIgnoreCase("DESC")) {
            throw new RuntimeException("Use ASC or DESC only");
        }

        return jopDao.sortByExperience(ascOrDesc);
    }

    @Override
    public Job getJobByEmployeeId(Long employeeId) {
        return jopDao.getJobByEmployeeId(employeeId);
    }

    @Override
    public void deleteDescriptionColumn() {
        jopDao.deleteDescriptionColumn();
    }
}
