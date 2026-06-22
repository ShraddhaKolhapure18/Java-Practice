public class BubbleSort1{

public static void print(int arr[]){
for(int ele :arr) {
System.out.print(ele+" ");
}
System.out.println(" ");
}
public static void main(String []args){

 int arr[]={-4,-2,1,4,7,4,0};
 int n = arr.length;
 print(arr);
int swaps = 0;
for(int i=0; i<n-1; i++){
 for(int j=0; j<n-1-i; j++){//To make passes or interation less we can minus i from n 
  if(arr[j]>arr[j+1]){
  int temp=arr[j];
  arr[j]=arr[j+1];
  arr[j+1]=temp;
  swaps++;
  }
 }
if(swaps==0) break;
}
 print(arr);
 }
}