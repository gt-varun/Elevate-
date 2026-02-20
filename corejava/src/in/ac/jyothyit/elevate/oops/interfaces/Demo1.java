/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package in.ac.jyothyit.elevate.oops.interfaces;

/**
 *
 * @author Admin
 */
public class Demo1 {
    public static void main(String[] args) {
        morning m1 = new morning();
        m1.greet();
        Greeting g2 = new evening();
        g2.greet();
        Greeting g3 = new night();
        g3.greet();
    }
}
