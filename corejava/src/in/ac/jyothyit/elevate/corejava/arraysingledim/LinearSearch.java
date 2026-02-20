/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package in.ac.jyothyit.elevate.corejava.arraysingledim;

/**
 *
 * @author Admin
 */
public class LinearSearch {
   public static boolean seach( int [ ] a , int key)

{ 

             boolean flag = false;

             for(int i=0;i<a.length;i++)

                   if (a[i]==key)

                       {

                           flag = true;

                             break;

                        }

      return flag;

}
}
