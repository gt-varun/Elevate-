
package in.ac.jyothyit.elevate.corejava.sampleprograms;

import java.util.Scanner;


public class CalculatorDemo {
    public static void main(String[] args) {
        int a,b;
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter the two numbers");
        a = scanner.nextInt();
        b = scanner.nextInt();
        scanner.close();
       System.out.println(Calculator.add(a ,b));
          System.out.println(Calculator.sub(a, b));
           System.out.println( Calculator.multiply(a, b));
                      System.out.println(Calculator.div(a, b));
                                  System.out.println(  Calculator.mod(a, b));
    
    }
 
}
