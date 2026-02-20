package in.ac.jyothyit.elevate.corejava.recursion;
public class Summation {
    public static int findSum(int n){
        if(n!=0)
            return n+findSum(n-1);
        else
            return n;
        
    }
}
