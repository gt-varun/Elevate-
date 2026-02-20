/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package in.ac.jyothyit.junit.ttd;

/**
 *
 * @author Admin
 */
public class Factorial {
    public static int findFactorial(int n){
        if(n==0 ||n==1){
            return 1;
        }
        return n*findFactorial(n-1);
    }
}
