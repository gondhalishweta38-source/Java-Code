import java.util.*;

public class WashMachine{
 public static void main(String[] args){
  Scanner sc =new Scanner(System.in);
 
  int N =sc.nextInt();

  if(N == 0 || N ==7000){
  System.out.println("Invalid Input");
   }

 if( N >=1 || N >= 2000){
     System.out.println("Time Estimated: 25 minutes");
  }

 if( N >=2001 || N >= 4000){
     System.out.println("Time Estimated: 35 minutes");
  }


  if( N >=4001 || N >= 6999){
     System.out.println("Time Estimated: 45 minutes");
  }

}
}