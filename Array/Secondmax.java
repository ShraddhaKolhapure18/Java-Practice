public class Secondmax{
  public static void main(String []args) {
  int arr[]={1,2,3,5,5,6};
  int max=arr[0];
  int smax=arr[0];
  for(int i=0;i<arr.length;i++){
     if(arr[i]>max) max=arr[i];
   }
  for(int i=0; i<arr.length; i++){
     if(arr[i]>smax && arr[i]!=max)
     smax=arr[i];
    }
System.out.println("maximum element is: "+max);
System.out.println("Second maximum element is: "+smax);

  }
}