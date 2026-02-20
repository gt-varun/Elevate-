/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package in.ac.jyothyit.elevate.corejava.procedural;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class TriangleDemo {
    public static void main(String[] args) {
        int a , b, c;
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter three sides of triangle");
        a= scanner.nextInt();
        b= scanner.nextInt();
        c= scanner.nextInt();
        scanner.close();
        System.out.println("Perimeter:"+Triangle.findPerimeter(a, b, c));
        System.out.println("area:"+Triangle.findArea(a, b, c));
    }
 
}
 