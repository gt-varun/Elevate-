/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package in.ac.jyothyit.elevate.corejava.Varargs;

/**
 *
 * @author Admin
 */
public class Varags {
    public static int sum(int... a){
        int total=0;
        for(int i =0;i<a.length;i++)
            total +=a[i];
        return total;
        
    }

    public static void main(String[] args) {
        System.out.println(sum(1));
         System.out.println(sum(1,2));
     System.out.println(sum(1,2,3));
    }

}