package PeakSoft.dao.daoImpl;

import PeakSoft.config.DatabaseConfig;
import PeakSoft.dao.JopDao;
import PeakSoft.models.Job;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JopDaoImpl implements JopDao {
    private final Connection connection = DatabaseConfig.getConnection();

    @Override
    public void createJobTable() {
        String sql = """
            CREATE TABLE IF NOT EXISTS jobs(
                id SERIAL PRIMARY KEY,
                position VARCHAR(50),
                profession VARCHAR(50),
                description VARCHAR(100),
                experience INT
            )
        """;
        try (Statement stmt = connection.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void addJob(Job job) {
        String sql = "INSERT INTO jobs(position, profession, description, experience) VALUES (?,?,?,?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, job.getPosition());
            ps.setString(2, job.getProfession());
            ps.setString(3, job.getDescription());
            ps.setInt(4, job.getExperience());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Job getJobById(Long jobId) {
        String sql = "SELECT * FROM jobs WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, jobId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Job(
                        rs.getLong("id"),
                        rs.getString("position"),
                        rs.getString("profession"),
                        rs.getString("description"),
                        rs.getInt("experience")
                );
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    @Override
    public List<Job> sortByExperience(String ascOrDesc) {
        List<Job> jobs = new ArrayList<>();
        String sql = "SELECT * FROM jobs ORDER BY experience " + ascOrDesc;
        try (Statement stmt = connection.createStatement()) {
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                jobs.add(new Job(
                        rs.getLong("id"),
                        rs.getString("position"),
                        rs.getString("profession"),
                        rs.getString("description"),
                        rs.getInt("experience")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return jobs;
    }

    @Override
    public Job getJobByEmployeeId(Long employeeId) {
        String sql = """
            SELECT j.* FROM jobs j
            JOIN employees e ON e.job_id = j.id
            WHERE e.id = ?
        """;
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, employeeId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Job(
                        rs.getLong("id"),
                        rs.getString("position"),
                        rs.getString("profession"),
                        rs.getString("description"),
                        rs.getInt("experience")
                );
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    @Override
    public void deleteDescriptionColumn() {
        String sql = "ALTER TABLE jobs DROP COLUMN description";
        try (Statement stmt = connection.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
