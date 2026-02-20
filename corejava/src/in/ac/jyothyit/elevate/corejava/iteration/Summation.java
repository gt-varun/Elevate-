/*write a class caleld as summation accept a number from the user.find the sum of first n natural numbers.*/
package in.ac.jyothyit.elevate.corejava.iteration;
public class Summation {
    public static int findSum(int n)
    {
      int sum=0;
      for(int i=1;i<=n;i++){
          sum+=i;
      }
      return sum;
    }   
}
