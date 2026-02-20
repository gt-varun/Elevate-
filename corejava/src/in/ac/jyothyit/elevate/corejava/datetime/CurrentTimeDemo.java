/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package in.ac.jyothyit.elevate.corejava.datetime;
import static in.ac.jyothyit.elevate.corejava.datetime.CurrentTime.getCurrentTime;
/**
 *
 * @author Admin
 */
public class CurrentTimeDemo {
     public static void main(String[] args) {
        System.out.println(getCurrentTime("hh:mm:ss"));
        System.out.println(getCurrentTime("HH:mm:ss"));
        System.out.println(getCurrentTime("hh:mm:ss a"));
        
     }
}

