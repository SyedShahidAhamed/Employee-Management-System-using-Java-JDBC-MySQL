package service;
import dao.EmployeeDAO;
import java.util.List;
import model.Employee;
public class EmployeeService {
    EmployeeDAO dao = new EmployeeDAO();

    public void addEmployee(Employee emp)
    {    Employee present = dao.searchEmployee(emp.getId());
        if(present != null)
        {
            
            System.out.println("Employee already Exist.");
            return;
        }

        boolean status = dao.addEmployee(emp);
        if(status)
        {
            System.out.println("Employee Added Successfully.");
        }
        else{
            System.out.println("Employee Not Added.");
        }
    }
    public void viewAllEmployees()
    {     List<Employee> employees = dao.viewAllEmployess();
          if(employees.isEmpty())
          {
            System.out.println("No Employees Data Found..");
            return;
          }
          System.out.println("Total Employees:"+employees.size());
          for(Employee emp :employees)
          {
            
            System.out.println("-------------------------------------");
            System.out.println("ID:"+" "+emp.getId());
            System.out.println("NAME:"+" "+emp.getName());
            System.out.println("AGE:"+" "+emp.getAge());
            System.out.println("DEPARTMENT:"+" "+emp.getDept());
            System.out.println("SALARY:"+" "+emp.getSalary());
          }
    }

    public void searchEmployee(int id)
    {
        Employee emp = dao.searchEmployee(id);
        if(emp == null)
        {
            System.out.println("Employee Not Found.");
        }
        else{
         System.out.println("--------------------------------");
        System.out.println("ID         : " + emp.getId());
        System.out.println("Name       : " + emp.getName());
        System.out.println("Age        : " + emp.getAge());
        System.out.println("Department : " + emp.getDept());
        System.out.println("Salary     : " + emp.getSalary());
        System.out.println("--------------------------------");
        }

    }

    public void updateEmployee(Employee emp){
        
        //update
                 boolean status  = dao.updateEmployee(emp);
                 if(status)
                 {
                    System.out.println("Employee Updated Successfully.");
                 }
                 else{
                    System.out.println("Employee Not Found.");
                 }
    }

    public void deleteEmployee(int id)
    {
        boolean status = dao.deleteEmployee(id);
        if(status)
        {
            System.out.println("Employee Deleted.");
        }
        else{
            System.out.println("Employee Not Found");
        }
    }
}
