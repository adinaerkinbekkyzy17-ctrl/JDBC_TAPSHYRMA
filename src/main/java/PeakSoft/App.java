package PeakSoft;

import PeakSoft.models.Employee;
import PeakSoft.models.Job;
import PeakSoft.service.EmployeeService;
import PeakSoft.service.JopService;
import PeakSoft.service.serviceImpl.EmployeeServiceImpl;
import PeakSoft.service.serviceImpl.jopServiceImpl;

import java.util.Map;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {


        JopService jopService=new jopServiceImpl();
        EmployeeService employeeService = new EmployeeServiceImpl();


        //jopService.createJobTable();
       // employeeService.createEmployee();


        //Job job1 = new Job("Mentor", "Java", "Backend developer", 3);
        //Job job2 = new Job("Instructor", "JavaScript", "Frontend developer", 2);

        //jopService.addJob(job1);
        //jopService.addJob(job2);


        //Employee emp1 = new Employee("Ali", "Bek", 25, "ali@gmail.com", 1);
        //Employee emp2 = new Employee("Aida", "Nur", 22, "aida@gmail.com", 2);

       // employeeService.addEmployee(emp1);
       // employeeService.addEmployee(emp2);


        //System.out.println("=== ALL EMPLOYEES ===");
        //employeeService.getAllEmployees().forEach(System.out::println);


        //System.out.println("\n=== FIND BY EMAIL ===");
        //System.out.println(employeeService.findByEmail("ali@gmail.com"));


       // System.out.println("\n=== EMPLOYEE WITH JOB ===");
        //Map<Employee, Job> result = employeeService.getEmployeeById(1L);
        //result.forEach((e, j) ->
                //System.out.println(e + " -> " + j));


       // System.out.println("\n=== EMPLOYEES BY POSITION ===");
        //employeeService.getEmployeeByPosition("Mentor")
              //  .forEach(System.out::println);


        //System.out.println("\n=== JOBS SORTED BY EXPERIENCE DESC ===");
       // jopService.sortByExperience("DESC")
         //       .forEach(System.out::println);

        //System.out.println(" PROGRAM FINISHED SUCCESSFULLY");
    }
    }

