package in.ac.jyothyit.elevate.corejava.switchstatement;
public class Seasons {
    public static String getSeasons(int n){
        String result = null ;
        switch(n){
            case 2:
            case 3:
            case 4:
            case 5:
                result="Summer";
                break;
            case 6:
            case 7:
            case 8:
            case 9:    
            result="Rainy";
            break;
            case 1:
            case 10:
            case 11:
            case 12:    
            result="winter";
            break ;
            default:
                System.out.println("out of range");
        }
        return result;
    }
}
