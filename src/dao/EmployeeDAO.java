package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Employee;
import util.DBconnection;
public class EmployeeDAO {
//QUERY
private static final String INSERT_EMPLOYEE ="INSERT INTO EMPLOYEES (ID,NAME,AGE,DEPT,SALARY) VALUES (?,?,?,?,?);";
private static final String VIEW_ALL = "SELECT * FROM EMPLOYEES;";
private static final String SEARCH_EMPLOYEE ="SELECT * FROM EMPLOYEES WHERE ID = (?);";
private static final String UPDATE_EMPLOYEE ="UPDATE EMPLOYEES SET NAME = (?), age = (?), dept=(?), salary=(?) WHERE id=(?);";
private static final String DELETE_EMPLOYEE = "DELETE FROM EMPLOYEES WHERE ID =(?);";
//Method to add Employees
public boolean addEmployee(Employee emp)
{
    //try-with-resources
    try(Connection con = DBconnection.getConnection();
         PreparedStatement ps = con.prepareStatement(INSERT_EMPLOYEE);
       ){
         //set values
          ps.setInt(1,emp.getId());
          ps.setString(2,emp.getName());
          ps.setInt(3, emp.getAge());
          ps.setString(4,emp.getDept());
          ps.setDouble(5, emp.getSalary());
          int rows_affected = ps.executeUpdate();
          return rows_affected > 0; //tells if the emp rolls are inserted or not
       }

       catch(SQLException e)
       {
            e.printStackTrace();
       }
       return false;//default
} 
    // VIEW ALL METHOD
    public List<Employee> viewAllEmployess()
    {
       List <Employee> employee =  new ArrayList<>();

       try( 
            Connection con = DBconnection.getConnection();
            PreparedStatement ps = con.prepareStatement(VIEW_ALL);
          )
       {
          ResultSet res = ps.executeQuery();
          while(res.next())
          {
               Employee emp =  new Employee();
               emp.setId(res.getInt("ID"));
               emp.setName(res.getString("NAME"));
               emp.setAge(res.getInt("AGE"));
               emp.setDept(res.getString("DEPT"));
               emp.setSalary(res.getDouble("SALARY"));
               employee.add(emp);
          }  
          res.close();

       } catch (SQLException e) {
          e.printStackTrace();
       }
        return employee;
    }

    public Employee searchEmployee(int id)
    {
      try(Connection con = DBconnection.getConnection();
           PreparedStatement ps = con.prepareStatement(SEARCH_EMPLOYEE);
         )
        {
          ps.setInt(1, id); 
          ResultSet res = ps.executeQuery();
          if(res.next())
          {
               Employee emp =  new Employee();
               emp.setId(res.getInt("ID"));
               emp.setName(res.getString("NAME"));
               emp.setAge(res.getInt("AGE"));
               emp.setDept(res.getString("DEPT"));
               emp.setSalary(res.getDouble("SALARY"));
               return emp;
          }

        } catch (SQLException e) {
       e.printStackTrace();
       }
          return null; 
    }
    public boolean  updateEmployee(Employee emp)
    {    
        try(Connection con = DBconnection.getConnection();
            PreparedStatement ps = con.prepareStatement(UPDATE_EMPLOYEE);
           ){
             
               ps.setString(1, emp.getName());
               ps.setInt(2, emp.getAge());
               ps.setString(3, emp.getDept());
               ps.setDouble(4, emp.getSalary());
               ps.setInt(5, emp.getId());

        int rows = ps.executeUpdate();
         
        return rows > 0 ;

        } catch (SQLException e) {
          e.printStackTrace();
        }
        return false;
    }

    public boolean  deleteEmployee(int id)
    {
     
          try( Connection con = DBconnection.getConnection();
               PreparedStatement ps =con.prepareStatement(DELETE_EMPLOYEE);
               )
               {
                    ps.setInt(1, id);
                    int rows =ps.executeUpdate();
                    return rows > 0;
                    
          } catch (SQLException e) {
               e.printStackTrace();
          }
          return false;

    }
}
