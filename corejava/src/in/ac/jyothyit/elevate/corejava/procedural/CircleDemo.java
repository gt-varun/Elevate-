
package in.ac.jyothyit.elevate.corejava.procedural;

import java.util.Scanner;


public class CircleDemo {
    public static void main(String[] args) {
        int radius;
        Scanner scanner = new Scanner(System.in);
        System.out.println("entrer the radius");
        radius = scanner.nextInt();
        scanner.close();
        System.out.println("perimeter:"+Circle.findPerimeter(radius));
        System.out.println("Area:"+Circle.findArea(radius));
        // similar to c language
        System.out.printf("%f\n",Circle.findPerimeter(radius));
        
        
    }
}
