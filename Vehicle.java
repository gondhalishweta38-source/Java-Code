import java.util.*;

public class Vehicle{
 public static void main(String[] args){
    Scanner sc =new Scanner(System.in);

    int V =sc.nextInt();
    int W =sc.nextInt();

    float res =((4*V)-W)/2;
  
    if(W>=2 && W%2==0 && V<W){
      System.out.print("TW = " +(int)res +"\n" + "FW = " +(int)(V-res));
       }
    else{
      System.out.println("Invalid Output");
       }
}
}