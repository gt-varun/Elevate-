/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package in.ac.jyothyit.elevate.corejava.arraysingledim;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class MultiTableDemo {
    public static void main(String[] args) {
        int n;
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter the number ");
        n= scanner.nextInt();
        scanner.close();
        String[] s = MultiTable.getMultiTable(n);
       // for( String x: s)
           // System.out.println(x);
        for(int i =1; i<=10 ; i++)
            System.out.println(s[i]);
    }
}
