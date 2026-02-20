package in.ac.jyothyit.elevate.corejava.ifstatement;
import java.util.Scanner;
public class SeasonsDemo {
    public static void main(String[] args) {
  int n;
     Scanner scanner = new Scanner(System.in);
     System.out.println("enter the number");
     n=scanner.nextInt();
     scanner.close();
     System.out.println(Seasons.getSeasons(n));     
    }
}

