import java.util.Scanner;
public class Inputoutput
{
   public static void main(String[] args)
     {  
        int[] arr= new int[5];
         Scanner sc= new Scanner(System.in);
        //By default value of all the arrays is 0
        
        int n=arr.length;
        System.out.println("Array elements when no value is assigned ");
        for(int i=0;i<n;i++)
           {
              System.out.print(arr[i] +" ");
           }

        // taking Input
        System.out.print("Enter Array elements: ");
        for(int i=0;i<n;i++)  
           {
             arr[i]= sc.nextInt();
           }

        for(int i=0;i<n;i++)  
           {
            System.out.print(arr[i]+" ");
           }

        
     }

}


