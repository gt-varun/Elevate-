package in.ac.jyothyit.elevate.corejava.recursion;

import java.util.Scanner;

public class SummationDemo {
    public static void main(String[] args) {
        int n;
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter the number");
        n = scanner.nextInt();
        scanner.close();
        System.out.println(Summation.findSum(n));
    }
}
