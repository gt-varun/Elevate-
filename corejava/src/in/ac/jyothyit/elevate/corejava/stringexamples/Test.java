/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package in.ac.jyothyit.elevate.corejava.stringexamples;
import java.util.StringTokenizer;
public class Test {
    public static void main(String[] args) {
        String str = "i am leaning JAVA";
        StringTokenizer st = new StringTokenizer(str);
        while(st.hasMoreTokens())
            System.out.println(st.nextToken());
    }
}
