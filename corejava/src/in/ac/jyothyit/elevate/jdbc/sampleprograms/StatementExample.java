/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package in.ac.jyothyit.elevate.jdbc.sampleprograms;

/**
 *
 * @author Admin
 */
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class StatementExample {
    public static void main(String[] args) {
        Connection con = null;
        Statement st = null;
        ResultSet rs = null;
       
        String driver = "com.mysql.cj.jdbc.Driver";
        String url = "jdbc:mysql://localhost:3306/organization";
        String username = "root";
        String password = "";

        try
        {
            Class.forName(driver);
            con = DriverManager.getConnection(url,username,password);
           
            con.setAutoCommit(false);
           
            st = con.createStatement();
            st.addBatch("update employees set salary = 1111 where emp_id = 201");
            st.addBatch("update employees set salary = 1111 where emp_id = 202");
            st.addBatch("delete from employees where emp_id = 203");
            st.addBatch("delete from employees where emp_id = 204");
            int rv[] = st.executeBatch();
            for ( int i : rv )
            System.out.println(i);
           
            con.commit();
            st.close();
            con.close();
        }
        catch(ClassNotFoundException cnfe)
        {
            System.out.println(cnfe);
        }
        catch(SQLException sqle)
        {
            System.out.println(sqle);
        }
    }
}

