public class Duplicate1{
 public static void main(String []args){
  int arr[]={1,2,3,4,4,5};
  int n=arr.length;
  int duplicate=0;
  for(int i=0;i<n;i++){
    for(int j=i+1; j<n; j++){
     if(arr[i]==arr[j]) duplicate=arr[i];
   }
  }
  System.out.println(duplicate);
 }
}