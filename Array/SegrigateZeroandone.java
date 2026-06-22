public class SegrigateZeroandone{
public static void main(String []args){
  int arr[]={1,1,1,0,0,0,0,0,1,1,0,1};
  int NoOfZeros=0;
  int NoOfOnes=0;
  for(int ele : arr){
  if(ele==0) NoOfZeros++;
  if(ele==1) NoOfOnes++;
  }
for(int i=0;i<NoOfZeros;i++){
  arr[i]=0;
  }
for(int i=NoOfZeros;i<arr.length;i++){
  arr[i]=1;
  }
for(int ele : arr){
System.out.print(ele+" ");
}
 }
}