package in.ac.jyothyit.elevate.GUI.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import in.ac.jyothyit.elevate.GUI.Dao.EmployeeDao;
import in.ac.jyothyit.elevate.GUI.Dom.Employee;
import in.ac.jyothyit.elevate.GUI.Utils.jdbcUtilities;

import java.util.logging.Level;
import java.util.logging.Logger;

public class EmployeeDaoImpl implements EmployeeDao {

    private static final Logger LOGGER = Logger.getLogger(EmployeeDaoImpl.class.getName());

    @Override
    public List<Employee> getAllEmployees() {
        List<Employee> employeeList = new ArrayList<>();
        String query = "SELECT * FROM employees";

        try (Connection con = jdbcUtilities.getConnection("company");
             PreparedStatement pst = con.prepareStatement(query);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                Employee employee = new Employee(
                        rs.getInt("emp_id"),
                        rs.getString("emp_name"),
                        rs.getString("gender"),
                        rs.getInt("salary"),
                        rs.getString("email"),
                        rs.getInt("dept_no")
                );
                employeeList.add(employee);
            }

        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, null, ex);
        }

        return employeeList;
    }

    @Override
    public int delete(int empid) {
        Connection con=null;
        PreparedStatement pst= null;
        String sql="delete from employees where emp_id=?";
        int n=0;
        try{
            con=jdbcUtilities.getConnection("company");
            pst=con.prepareStatement(sql);
            pst.setInt(1,empid);
            n=pst.executeUpdate();
        }
        catch(SQLException sqle){
            System.out.println("EmployeeDaoImpl "+sqle);
        }
        return n;
    }

    @Override
    public int update(Employee employee) {
        return 0;
    }

    @Override
    public int insert(Employee employee) {
    Connection con=null;
        PreparedStatement pst=null;
        
        String sql="Insert into employees values(?,?,?,?,?,?)";
        int n=0;
        try
        {
            con=jdbcUtilities.getConnection("company");
            pst=con.prepareStatement(sql);
            pst.setInt(1,employee.getEmpId());
            pst.setString(2,employee.getEmpName());
            pst.setString(3,employee.getGender());
            pst.setInt(4,employee.getSalary());
            pst.setString(5,employee.getEmail());
            pst.setInt(6,employee.getDeptNo());
            n=pst.executeUpdate();
        }
        catch(SQLException sqle)
        {
            
        }
    
    return n;
    }
}