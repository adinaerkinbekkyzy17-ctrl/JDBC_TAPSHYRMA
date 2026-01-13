package PeakSoft.service.serviceImpl;

import PeakSoft.dao.EmployeeDao;
import PeakSoft.dao.daoImpl.EmployeeDaoImpl;
import PeakSoft.models.Employee;
import PeakSoft.models.Job;
import PeakSoft.service.EmployeeService;

import java.util.List;
import java.util.Map;

public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeDao employeeDao = new EmployeeDaoImpl();

    @Override
    public void createEmployee() {
        employeeDao.createEmployee();
    }

    @Override
    public void addEmployee(Employee employee) {


        if (employee.getAge() < 18) {
            throw new RuntimeException("Employee age must be 18+");
        }

        if (employeeDao.findByEmail(employee.getEmail()) != null) {
            throw new RuntimeException("Email already exists");
        }

        employeeDao.addEmployee(employee);
    }

    @Override
    public void dropTable() {
        employeeDao.dropTable();
    }

    @Override
    public void cleanTable() {
        employeeDao.cleanTable();
    }

    @Override
    public void updateEmployee(Long id, Employee employee) {

        if (employee.getAge() < 18) {
            throw new RuntimeException("Employee age must be 18+");
        }

        employeeDao.updateEmployee(id, employee);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeDao.getAllEmployees();
    }

    @Override
    public Employee findByEmail(String email) {
        return employeeDao.findByEmail(email);
    }

    @Override
    public Map<Employee, Job> getEmployeeById(Long employeeId) {
        return employeeDao.getEmployeeById(employeeId);
    }

    @Override
    public List<Employee> getEmployeeByPosition(String position) {
        return employeeDao.getEmployeeByPosition(position);
    }
}
