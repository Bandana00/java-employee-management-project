
package model;
public class Employee {
    private int id;
    private String fName;
    private String gender;
    private String department;
    private String jobTitle;
    private double salary;
    
  

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getfName() {
        return fName;
    }

    public void setfName(String fName) {
        this.fName = fName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    
    public Employee() {
    }

    
    public Employee(int id, String fName, String gender, String department, String jobTitle, double salary) {
        this.id = id;
        this.fName = fName;
        this.gender = gender;
        this.department = department;
        this.jobTitle = jobTitle;
        this.salary = salary;
    }
    
    
    
}
