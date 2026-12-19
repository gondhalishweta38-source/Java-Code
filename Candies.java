import java.util.*;

public class Candies{
 public static void main(String[] args){
  Scanner sc=new Scanner(System.in);
  
  int N =10;
  int k =sc.nextInt();
 
 if(k <=5 && k > 0){
  System.out.print("NUMBER OF CANDIES SOLD : "+k + "\n" + "NUMBER OF CANDIES LEFT : " +(N - k));
 }
 else{
   System.out.println("INVALID INPUT");
  }
 }
}
 
