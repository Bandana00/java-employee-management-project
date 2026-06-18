
package service;

import model.Employee;
import java.sql.*;
import repository.DbConnection;

public class EmployeeService {
    public Employee createEmployee(Employee employee){
    String sql="INSERT INTO employees (fullname,gender,department,job_title,salary)"
            +"VALUES ('%s','%s','%s','%s',%f)";
    String formmatedSql=sql.formatted(employee.getfName(),employee.getGender(),
            employee.getDepartment(),employee.getJobTitle(),employee.getSalary());
    
        try {
            Statement statement=DbConnection.getConnection().createStatement();
            statement.executeUpdate(formmatedSql);
            
            return employee;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public ResultSet getEmployees(){
        String sql="SELECT * FROM employees";
        try{
            Statement s=DbConnection.getConnection().createStatement();
            ResultSet resultSet=s.executeQuery(sql);
            return  resultSet;
        }
        catch(Exception e){
            e.printStackTrace();
        }
        return null;
    }
    
    public Employee updateEmployee(Employee employee){
    String sql="UPDATE employees SET fullname='%s', "
            + " gender='%s', department='%s' , job_title='%s', "
            + " salary=%f WHERE id=%d ";
    
    String formattedSql=sql.formatted(employee.getfName(),employee.getGender(),employee.getDepartment(),
            employee.getJobTitle(),employee.getSalary(),employee.getId());
    
      try {
            Statement statement=DbConnection.getConnection().createStatement();
            statement.executeUpdate(formattedSql);
            
            return employee;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    public int deleteEmplyee(Employee emp){
    //Delete a row from the employees table
    String sql="DELETE FROM employees WHERE id=%d";
    String formattedSql=sql.formatted(emp.getId());
    
    try{
    Statement statement=DbConnection.getConnection().createStatement();
    statement.executeUpdate(formattedSql);
    return 1;
    }
    catch(Exception e){
    e.printStackTrace();
    }
    
    return 0;
    }
}
