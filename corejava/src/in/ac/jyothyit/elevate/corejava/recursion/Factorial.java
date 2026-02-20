/* write a class called as factorial to find the factorial slove this by iteration and recursion*/
package in.ac.jyothyit.elevate.corejava.recursion;
public class Factorial {
    public static int findFact(int f)
    {
        if(f>=1)
            return f*findFact(f-1);
        else
            return 1;
    }    
}
