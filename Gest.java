import java.util.*;

public class Gest{
 public static void main(String[] args){
  Scanner sc =new Scanner(System.in);

  int a =sc.nextInt();
  int E[] =new int[a];
  int L[] =new int[a];

  for(int i=0;i<a;i++)
    E[i] =sc.nextInt();

  for(int i=0;i<a;i++)
    L[i] =sc.nextInt();

  int sum =0, max =0;

   for(int i=0;i<a;i++){
    sum += E[i] -L[i];
    max =Math.max(sum,max);
   }
System.out.println("Maximum No of Gest : " +max);
}
} 
    


