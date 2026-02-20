/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package in.ac.jyothyit.elevate.corejava.looping;

/**
 *
 * @author Admin
 */
public class Intlooping {
    public static void main(String[] args) {
        

    int [] a = {1, 2,3,4,5};
    // traditional for loop 
   for( int i= 0 ; i < a.length ; i++)
        System.out.println(a[i]);
// enchanced for loop 
    for ( int x : a)
        System.out.println(x);
    // local variable inferencs( Java 10)
    for( var x : a )
      System.out .println(x);
}

}