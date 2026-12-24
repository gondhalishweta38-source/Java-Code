import java.util.*;

public class Train{
 public static void main(String[] args){
  Scanner sc =new Scanner(System.in);

  int T[][] =new int[3][3];
  int avg[] =new int[3];
  int max =0;

  for(int i=0;i<3;i++){
    for(int j=0;j<3;j++){
      T[i][j] =sc.nextInt();
       if(T[i][j]<1 || T[i][j]>100){
           T[i][j] =0;
         }
       }
     }

  for(int i=0;i<3;i++){
    for(int j=0;j<3;j++){
      avg[i] =avg[i] +T[j][i];
     }
      avg[i] =avg[i] / 3 ;
   
  }

for(int i=0;i<3;i++){
    if(avg[i] > max ){
       max =avg[i];
               }
      }
  
  for(int i=0;i<3;i++){
   if(avg[i] == max){
     System.out.println("Trainee Number : " +(i+1));
   }
  }
 
 for(int i=0;i<3;i++){
   if(avg[i] <70){
    System.out.println("All trainees are unfit");
   }
  }
 }
}