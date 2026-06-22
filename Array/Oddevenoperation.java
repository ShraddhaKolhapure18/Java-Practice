//multiply odd indexed element by 2 and add 10 to even indexed element 

public class Oddevenoperation
{
  public static void main(String []args)
   {  int i=0;
     int arr[]={1,4,5,6,7,8,9,2};
     for(i=0;i<arr.length;i++) 
       { // arr[i] refers to element and only i refers to index
        if(i%2 !=0) arr[i]=2*arr[i];

        else arr[i]=arr[i]+10;
       }
        System.out.println(arr);
   }

}