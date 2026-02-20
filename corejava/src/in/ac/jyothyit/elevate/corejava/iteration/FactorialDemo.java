package in.ac.jyothyit.elevate.corejava.iteration;

import java.util.Scanner;

public class FactorialDemo {
    public static void main(String[] args) {
        int f;
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter the number ");
        f=scanner.nextInt();
        scanner.close();
        System.out.println(Factorial.findFact(f));
    }
  
}
