
package repository;
import java.sql.Connection;
import java.sql.DriverManager;
public class DbConnection { //Utility Class
    
    private static final String URL="jdbc:mysql://localhost:3306/jt_core";
    private static final String USERNAME="root";
    private static final String PASSWORD="gu*56#di*";
        
private DbConnection(){}
public static Connection getConnection(){
    try {
        Connection c=DriverManager.getConnection(URL,USERNAME,PASSWORD);
        return c;
    } catch (Exception e) {
        e.printStackTrace();
    }
    return null;
}
}
