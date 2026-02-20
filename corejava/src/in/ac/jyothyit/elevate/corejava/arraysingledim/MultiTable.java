
package in.ac.jyothyit.elevate.corejava.arraysingledim;


public class MultiTable {
    public static String[] getMultiTable(int n){
        String[] str = new String[11];
        for(int i=1;i<=10;i++)
   str[i]= n + " x " +i+"="+n*i;         
        return str;
    } 
}
