package practice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class MySQLConnection {
    
    public Connection getConnection()
    {
        Connection con;
        try {     
               String myDriver = "com.mysql.cj.jdbc.Driver";
               String url = "jdbc:mysql://localhost:3306/";
               
               Class.forName(myDriver);
               con = DriverManager.getConnection(url, "root", "");    
               createDatabaseAndTables(con);   
               con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Stud_DB", "root", "");
               
               return con;
        }
        catch(Exception e){
            e.printStackTrace();
            return null;
        }
    }

   
    private void createDatabaseAndTables(Connection con)
    {
        try {
            Statement st = con.createStatement();

            
            st.executeUpdate("CREATE DATABASE IF NOT EXISTS Stud_DB");
            st.executeUpdate("USE Stud_DB");

          
            String createCourseTable = "CREATE TABLE IF NOT EXISTS course_tbl ("
                    + "course_id INT AUTO_INCREMENT PRIMARY KEY, "
                    + "course_name VARCHAR(50), "
                    + "course_desc TEXT"
                    + ")";
            st.executeUpdate(createCourseTable);

         
            String createStudentTable = "CREATE TABLE IF NOT EXISTS student_tbl ("
                    + "stud_id INT AUTO_INCREMENT PRIMARY KEY, "
                    + "stud_fname VARCHAR(50), "
                    + "stud_lname VARCHAR(50), "
                    + "course_id INT, "
                    + "FOREIGN KEY (course_id) REFERENCES course_tbl(course_id) "
                    + "ON DELETE SET NULL ON UPDATE CASCADE"
                    + ")";
            st.executeUpdate(createStudentTable);

            System.out.println("Database and tables created successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void executeSQLQuery(String query,String message)
    {
        Connection con = getConnection();
        Statement st;
        try {
            st = con.createStatement();
            
            if((st.executeUpdate(query)) == 1)
            {
                System.out.println("Success: " + message);
            }
            else {
                System.out.println("Failed: " + message);
            }
        } catch(Exception ex){
            ex.printStackTrace();
        }
    }
}