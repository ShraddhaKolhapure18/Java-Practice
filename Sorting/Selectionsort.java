public class Selectionsort{

  public static void print(int arr[]){
  
   for(int ele : arr){
     System.out.print(ele+" ");
   }
  }
  public static void main(String []args){
  int arr[]={1,4,7,4,9,4,9,6};
  int n=arr.length;
  print(arr);

 for(int i=0;i<n-1;i++){
  int min =Integer.MAX_VALUE;
  int index=-1;
  
  for(int j=i;j<n;j++){
  if(arr[j]<min) {
    min=arr[j];
    index=j;
     }
    }
int temp=arr[i];
arr[i]=arr[index];
arr[index]=temp;
  }  
print(arr);
 }
}