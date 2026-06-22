//Rotate array 
public class RotateArray{
  public static void main(String []args){
   int arr[]={1,2,3,4,5,6,7};
   int n=arr.length;
   int d=3;//rotate array by 3
   d%=n;
 
   reverse(arr,0,d-1);
   reverse(arr,d,n-1);
   reverse(arr,0,n-1);
   
   System.out.print("Rotated array is:");
   for(int ele :arr){
   System.out.print(ele+" ");
   }
  }
public static void reverse(int arr[],int i,int j){
    
    while(i<j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp; 
        i++;
        j--;
      }
     }
}