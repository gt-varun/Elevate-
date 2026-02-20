/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package in.ac.jyothyit.elevate.oops;

/**
 *
 * @author Admin
 */
public class Employee {
    private String Eid;
    private String Ename;
    private String gender;
    private float salary;
    private String Email;

    public Employee(String Eid, String Ename, String gender, float salary, String Email) {
        this.Eid = Eid;
        this.Ename = Ename;
        this.gender = gender;
        this.salary = salary;
        this.Email = Email;
    }

    @Override
    public String toString() {
        return "Employee{" + "Eid=" + Eid + ", Ename=" + Ename + ", gender=" + gender + ", salary=" + salary + ", Email=" + Email + '}';
    }
    
}
