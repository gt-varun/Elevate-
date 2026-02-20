
package in.ac.jyothyit.elevate.corejava.procedural;
public class Triangle {
   public static double findPerimeter(int a , int b , int c){
           return a+b+c;
   }
   public static double findArea(int a ,int b, int c){
      double s = (a+b+c)/2.0;
      double area = Math.sqrt(s*(s-a)*(s-b)*(s-c));
      return area;
      
   }
}
