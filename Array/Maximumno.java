//Maximum number in Array

public class Maximumno
{
   public static void main(String[] args)

  {
    int[] arr={1,23,4,56,6,7};
    int max=arr[0];
    int n = arr.length;
    
    for(int i=0; i<n; i++)
    {
        if(arr[i]>max) max=arr[i];
    }
   System.out.println("Maxmimum element in Array is: "+max);
  }
}