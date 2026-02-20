/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package in.ac.jyothyit.junit.oops;

/**
 *
 * @author Admin
 */
public class Cricle {
    int radius;
    public Cricle(int radius){
        this.radius=radius;
    }
    public double findPerimeter(){
        return 2*Math.PI*radius;
    }
    public double findArea(){
        return Math.PI*radius*radius;
    }
}

