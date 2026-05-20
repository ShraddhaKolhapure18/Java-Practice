//Print negative elements in array 
import java.util.Scanner;
public class NegativeElementaArray
{
  public static void main(String[] args)
  {
    //input  
    int[] arr= new int[8];
    Scanner sc = new Scanner(System.in);
    int n= arr.length;
      System.out.print("Enter Array elememnt : ");
    //input
    for(int i=0;i<n;i++)
     {
       arr[i]=sc.nextInt();
     }
     // output 
     System.out.print("You have Entered : ");
    for(int i =0;i<n;i++)
    { 
       System.out.print(arr[i]+" ");
    }
     System.out.println("Negative ellemnts in Array are : ");
    for(int i=0;i<n;i++)
    {
       if(arr[i]<0)
         {
             System.out.print(arr[i]);        
         }
    }

  }
}