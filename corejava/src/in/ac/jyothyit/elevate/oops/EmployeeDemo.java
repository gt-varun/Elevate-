/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package in.ac.jyothyit.elevate.oops;

/**
 *
 * @author Admin
 */
public class EmployeeDemo {
    public static void main(String[] args) {
        Employee E1 = new Employee("101","john","M",70000,"john123@mail.com");
         Employee E2 = new Employee("102","riya","F",80000,"riya123@gmail.com");
          Employee E3 = new Employee("103","peter","M",90000,"peter123@gmail.com");
         System.out.println(E1);
         System.out.println(E2);
         System.out.println(E3);
         Employee[] employee = new Employee[3];
         employee[0]=new Employee("201","rita","M",60000,"rita123@mail.com");
         employee[1]=new Employee("202","mary","F",20000,"mary123@mail.com");
         employee[2]=new Employee("203","lisa","F",50000,"lisa123@mail.com");
         for(Employee e :employee){
             System.out.println(e);
         }
             
         
         
    }
}
