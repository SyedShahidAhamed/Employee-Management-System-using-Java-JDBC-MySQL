package model;

public class Employee {
    //Employee data variables
    private int id;
    private String name;
    private int age;
    private String dept;
    private Double salary;

    //default constructor
    public Employee() {
    }

    //assigning values
    public Employee(int id, String name, int age, String dept, Double salary) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.dept = dept;
        this.salary = salary;
    }
    
    //Getters 
    public int getAge()
    {
        return age;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDept() {
        return dept;
    }

    public Double getSalary() {
        return salary;
    }

    //setters

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }
 //override to string to customise our default print pattern
    @Override
    public String toString() {
        return "Employee {" +
                "ID=" + id +
                ", Name='" + name + '\'' +
                ", Age=" + age +
                ", Department='" + dept + '\'' +
                ", Salary=" + salary +
                '}';
    }
    
}
