public class Lengthofarray
{
  public static void main(String[] args)
   {  //prints length of array 
      int[] arr={2,4,5,67,8,76,544,3,21,23,234,324};
      System.out.println("Length of Array is: "+arr.length);

      // elements in array 
      System.out.print("Elements in Array are: ");
      for(int i =0;i<12;i++)
        {
          System.out.print(arr[i]+" ");
        }

     // alternative way to write loop for Array
      System.out.println("Below loop is created using arr.length ");
     for(int i=0;i<arr.length;i++)
          { 
             System.out.print(arr[i]+" ");
          } 
   }

}