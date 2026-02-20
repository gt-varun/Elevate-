/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package in.ac.jyothyit.elevate.GUI.Dao;

import in.ac.jyothyit.elevate.GUI.Dom.Employee;
import java.util.*;
/**
 *
 * @author Admin
 */
public interface EmployeeDao {
    public List<Employee> getAllEmployees();
    public int delete(int empId);
    public int update(Employee empolyee);
    public int insert(Employee employee);

    
}
