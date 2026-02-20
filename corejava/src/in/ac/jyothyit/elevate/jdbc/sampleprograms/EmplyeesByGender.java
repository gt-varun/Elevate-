/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package in.ac.jyothyit.elevate.jdbc.sampleprograms;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class EmplyeesByGender {
    public static void main(String[] args) {
        Connection con = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        String driver = "com.mysql.cj.jdbc.Driver";
        String url = "jdbc:mysql://localhost:3306/organization";
        String username = "root";
        String password = "";
        String sql = "Select * from employees where gender = ? ;";  // Corrected typo
        String gender = null;
        System.out.println("Gender=");
        Scanner scanner = new Scanner(System.in);
        gender = scanner.next();
        scanner.close();
        
        try {
            Class.forName(driver);
            con = DriverManager.getConnection(url, username, password);
            
            pst = con.prepareStatement(sql);
            pst.setString(1,gender);
            rs = pst.executeQuery();
            
            while(rs.next()){
                System.out.println(
                rs.getInt("emp_id")+" "+
                rs.getString("emp_name"));
            }
            pst.close();
            con.close();
        } catch (ClassNotFoundException cnfe) {
            System.out.println(cnfe);
        } catch (SQLException sqle) {
            System.out.println(sqle);
        }
    }
} 
    

