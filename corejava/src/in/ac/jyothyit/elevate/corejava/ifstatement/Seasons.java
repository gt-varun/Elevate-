
package in.ac.jyothyit.elevate.corejava.ifstatement;

public class Seasons {
    public static String getSeasons(int n){
        if(n==2||n==3||n==4||n==5){
         return "Summer"; 
        }
        else if(n==6||n==7||n==8||n==9){
            return "Rainy";
        }
        else if(n==10||n==11||n==12||n==1){
            return " Winter";
        }
        else 
        {
            return "month not valid";
        }
}
}
