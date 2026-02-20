/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package in.ac.jyothyit.elevate.jdbc.sampleprograms;

/**
 *
 * @author Admin
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.PreparedStatement;

public class PreparedStatementExample {
    public static void main(String[] args) {
        Connection con = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
       
        String driver = "com.mysql.cj.jdbc.Driver";
        String url = "jdbc:mysql://localhost:3306/organization";
        String username = "root";
        String password = "";

        String sql = "update employees set salary = ? where emp_id = ?";
       
        try
        {
            Class.forName(driver);
            con = DriverManager.getConnection(url,username,password);
           
            con.setAutoCommit(false);
           
            pst = con.prepareStatement(sql);
           
            pst.setInt(1,2222);
            pst.setInt(2,201);
            pst.addBatch();
           
            pst.setInt(1,2222);
            pst.setInt(2,202);
            pst.addBatch();
           
            pst.setInt(1,2222);
            pst.setInt(2,203);
            pst.addBatch();

            int rv[] = pst.executeBatch();
            for ( int i : rv )
            System.out.println(i);
           
            con.commit();
           
            pst.close();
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
