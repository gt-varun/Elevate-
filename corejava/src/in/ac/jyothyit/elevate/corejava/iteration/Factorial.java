/* write a class called as factorial to find the factorial slove this by iteration and recursion*/
package in.ac.jyothyit.elevate.corejava.iteration;
public class Factorial {
    public static int findFact(int n){
        int f=1;
        for(int i=1;i<=n;i++)
            f*=i;
        return f;
    }
}
