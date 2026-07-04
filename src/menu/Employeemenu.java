package menu;
import java.util.InputMismatchException;
import java.util.Scanner;
import loginaccess.Login;
import model.Employee;
import service.EmployeeService;
public class Employeemenu {

     public static void start(){
        Scanner sc = new Scanner(System.in);
        Scanner credentials = new Scanner(System.in);
        EmployeeService service = new EmployeeService();
       
         //Login Acess
          int login_attempts = 3; 

           boolean access = true;

           while(access)
           {
            System.out.println("------------EMPLOYEE MANAGEMENT LOGIN PORTAL-----------");
            System.out.println("Enter UserName:");
            String username = credentials.nextLine();
            System.out.println("Enter Password:");
            String password = credentials.nextLine();
            if(Login.loginAccess(username, password))
            {
                System.out.println("Login Successfull.");
                System.out.println("");
                System.out.println("!Welcome to Employee Management System!");
                break ;
            }
            else{
                login_attempts--;

            System.out.println(" Invalid Credentials.");
            System.out.println("Attempts Left : " + login_attempts);

            }
           }
              if(login_attempts == 0){

                    System.out.println("Too many failed attempts.");
                    System.out.println("Application Closed.");

                        credentials.close();
                        return;
                    }

        int choice;
        try{
        do {

            System.out.println("\n========================================");
            System.out.println("   EMPLOYEE MANAGEMENT SYSTEM");
            System.out.println("========================================");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();
         
            switch (choice) {

                

                    // Add Employee
                    case 1:

                                    System.out.print("Enter ID : ");
                                    int id = sc.nextInt();
                                    sc.nextLine();

                                    System.out.print("Enter Name : ");
                                    String name = sc.nextLine();
                                    if(name.isBlank()){
                                    System.out.println("!Name cannot be empty.!");
                                    break;
                                   }

                                    System.out.print("Enter Age : ");
                                    int age = sc.nextInt();
                                    sc.nextLine();
                                    if(age < 18)
                                    {
                                        System.out.println("!Age must be greater than 18!");
                                        break;
                                    }

                                    System.out.print("Enter Department : ");
                                    String dept = sc.nextLine();
                                     if(dept.isBlank()){
                                        System.out.println("!Department cannot be empty.!");
                                        break;
                                    }
                                    System.out.print("Enter Salary : ");
                                    double salary = sc.nextDouble();
                                    sc.nextLine();
                                    if(salary < 0){
                                        System.out.println("!Salary cannot be negative.!");
                                        break;
                                    }

                                    Employee emp =
                                            new Employee(id,name,age,dept,salary);

                                    service.addEmployee(emp);

                                    break;


                case 2:

                    // View Employees
                      service.viewAllEmployees();
                    break;

               

                    // Search Employee
                    case 3:

                                System.out.print("Enter Employee ID : ");

                                int searchId = sc.nextInt();

                                service.searchEmployee(searchId);

                                break;

                    

                

                    // Update Employee
                    case 4:

                            System.out.print("Employee ID : ");
                            int updateId = sc.nextInt();
                            sc.nextLine();

                            System.out.print("New Name : ");
                            String newName = sc.nextLine();
                            
                            if(newName.isBlank()){
                             System.out.println("! Name cannot be empty.!");
                            break;
                            }
                            System.out.print("New Age : ");
                            int newAge = sc.nextInt();
                            sc.nextLine();
                            if(newAge < 18)
                             {
                                 System.out.println("!Age must be greater than 18!");
                                  break;
                             }

                            System.out.print("New Department : ");
                            String newDept = sc.nextLine();
                            if(newDept.isBlank()){
                                System.out.println("!Department cannot be empty.!");
                                break;
                            }

                            System.out.print("New Salary : ");
                            double newSalary = sc.nextDouble();
                            sc.nextLine();
                            if(newSalary < 0){
                                System.out.println("!Salary cannot be negative.!");
                                break;
                            }

                            Employee updated =
                                    new Employee(updateId,newName,newAge,newDept,newSalary);

                            service.updateEmployee(updated);

                            break;

                    

                

                    // Delete Employee
                       case 5:

                            System.out.print("Enter Employee ID : ");

                            int deleteId = sc.nextInt();

                            service.deleteEmployee(deleteId);

                            break;

                    

                case 6:

                   System.out.println();
                    System.out.println("==================================");
                    System.out.println("Thank You For Using");
                    System.out.println("Employee Management System");
                    System.out.println("==================================");
                    break;

                default:

                    System.out.println("Invalid Choice");

            }

        } while (choice != 6);

        sc.close();
    }catch(InputMismatchException e){
        System.out.println("Check : Invalid Input Type.");
       sc.nextLine();

   }
  }   
    }




