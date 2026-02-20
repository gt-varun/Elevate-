/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package in.ac.jyothyit.elevate.jdbc.sampleprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class EmployeeDelete {
     public static void main(String[] args) {
        Connection con = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        
        String driver = "com.mysql.cj.jdbc.Driver";
        String url = "jdbc:mysql://localhost:3306/organization";
        String username = "root";
        String password = "";
        String sql = "delete from employees where emp_id = ? ;";  // Corrected typo
        int empId;
        
        
        System.out.println("empIdr=");
        Scanner scanner = new Scanner(System.in);
         empId= scanner.nextInt();
        scanner.close();
        
        try {
            Class.forName(driver);
            con = DriverManager.getConnection(url, username, password);
            
            pst = con.prepareStatement(sql);
            pst.setInt(1,empId);
            
            int n = pst.executeUpdate();
            if(n==1)
                System.out.println("Delete sucessful......");
            else
                System.out.println("not found..............");
            pst.close();
            con.close();
        } catch (ClassNotFoundException cnfe) {
            System.out.println(cnfe);
        } catch (SQLException sqle) {
            System.out.println(sqle);
        }
    }
} 

