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
public class LinearSearchDemo {
    public static void main(String[] args) {
        int n;
        int key;
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter the number of elements");
        n = scanner.nextInt();
        int[] a = new int[n];
        System.out.println("enter the elements of array");
        for( int i =0;i<n;i++)
            a[i]=scanner.nextInt();
        System.out.println("enter the key to be found");
        key = scanner.nextInt();
        scanner.close();
        boolean b= LinearSearch.seach(a, key);
        if(b==true)
            System.out.println("KEY found");
        else 
            System.out.println("key not found ");          
    }
}
