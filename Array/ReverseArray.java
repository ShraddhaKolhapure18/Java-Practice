public class ReverseArray{
public static void main(String []args){
int arr[]={1,2,3,4,5,6,7,8};
int n=arr.length;
//int i=0;
//int j=n-1;
int i=2;
int j=5;
System.out.print(" Orginal elements are: ");
for(int ele : arr){
   System.out.print(ele+" ");
}

// if we have to reverse the array at given undex suppose from 2 to 5 then just change values of i and j to 2 and 5
while(i<j){
   int temp=arr[i];
   arr[i]=arr[j];
   arr[j]=temp;
   i++;
   j--;
  }

System.out.println("");
System.out.print(" Reversed elements are: ");
for(int ele : arr){
   System.out.print(ele+" ");
}
 }
}
