/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package in.ac.jyothyit.elevate.GUI.Utils;

/**
 *
 * @author Admin
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
public class jdbcUtilities {
      public static Connection getConnection(String dbName)
      {  
          Connection con = null;  

          String driver = "com.mysql.cj.jdbc.Driver";
          String url = "jdbc:mysql://localhost:3306/" + dbName;
          String username = "root";
          String password = "";

          try
          {
               Class.forName(driver);
               con = DriverManager.getConnection(url,username,password);
          }
          catch(ClassNotFoundException cnfe)
          {
               System.out.println("JdbcUtilities.getConnection : " + cnfe);
          }
          catch(SQLException sqle)
          {
               System.out.println("JdbcUtilities.getConnection : " + sqle);
          }

          return con;
      }

      public static void closeConnection(Connection con)
      {
          try
          {
               if ( con != null ) con.close();
          }
          catch (SQLException sqle)
          {
              System.out.println("JdbcUtilities.closeConnection() : " + sqle);
          }
      }

      public static void closeStatement(Statement st)
      {
          try
          {
              if ( st != null ) st.close();
          }
          catch (SQLException sqle)
          {
              System.out.println("JdbcUtilities.closeStatement() : " + sqle);
          }
      }
}
   

