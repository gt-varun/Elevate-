
package in.ac.jyothyit.elevate.corejava.sampleprograms;

import java.util.Scanner;

public class MaximumDemo {
    public static void main(String[] args) {
        int m,n;
        //read inputs from the user
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter 2 numbers");
        m=scanner.nextInt();
        n=scanner.nextInt();
        scanner.close();
        // dsiplay the output
        System.out.println(Maximum.findMax(m,n));
    }
}
/*write a class caleld as summation accept a number from the user.find the sum of first n natural numbers.*/