public class ReverseArray{
public static void main(String []args){
int arr[]={1,2,3,4,5,6,7,8};
int n=arr.length;
int i=0;
int j=n-1;
for(ele : arr){
   system.out.println("original elements are :"+ele);
}

 while(i<j){
   int temp=arr[i];
   arr[i]=arr[j];
   arr[j]=temp;
   i++;
   j--;
  }
for(ele : arr){
   system.out.println("Reversed elements are :"+ele);
}
 }
}