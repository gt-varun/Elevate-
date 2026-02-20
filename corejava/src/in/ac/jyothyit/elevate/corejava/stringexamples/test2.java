
package in.ac.jyothyit.elevate.corejava.stringexamples;


import java.util.StringTokenizer;
public class test2 {
   public static void main(String[] args) {
        String str = "1234-456-1234-3456";
        StringTokenizer st = new StringTokenizer(str,"-");
        while(st.hasMoreTokens())
            System.out.println(st.nextToken());
    }
}
 

