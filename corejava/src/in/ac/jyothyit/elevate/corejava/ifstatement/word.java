package in.ac.jyothyit.elevate.corejava.ifstatement;

public class word {
    public static String getWord( int n){
       if (n == 0){
            return "zero";
        } else if (n == 1) {
            return "one";
        } else if (n == 2) {
            return "two";
        } else if (n == 3) {
            return "three";
        } else if (n == 4) {
            return "four";
        } else if (n == 5) {
            return "five";
        } else if (n == 6) {
            return "six";
        } else if (n == 7) {
            return "seven";
        } else if (n == 8) {
            return "eight";
        } else if (n == 9) {
            return "nine";
        } else {
            return "Number out of range"; // Handle other cases or numbers greater than 9
        }
    }
        
           
}
