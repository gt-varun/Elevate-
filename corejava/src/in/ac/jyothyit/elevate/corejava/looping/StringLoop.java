package in.ac.jyothyit.elevate.corejava.looping;
public class StringLoop {
    public static void main(String[] args) {
        
    String [] colors ={ "red", "blue","green", "yellow "};
    for (int i =0 ; i<colors.length;i++)
      System.out.println(colors[i]);
   for ( String x : colors)
       System.out.println(x);
   for ( var x : colors)
       System.out.println(x);
}
}