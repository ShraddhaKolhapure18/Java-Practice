public class SortingBasics{
 public static void main(String []args){
 int arr[]={0,1,2,4,3,5};
 sort(arr);
 System.out.print(sort(arr));

 for(int ele : arr){
  System.out.print(ele);
  }
 }
public static Boolean sort(int arr[]){
  
  for(int i=0; i<arr.length-1; i++){
    if(arr[i]>arr[i+1]){
      return false;
    }
  }
 return true;
 }

}