public class Binarysearch{
  public static void main(String []args){
   
    int arr[]={1,3,5,68,8,6,55,6};
    int target=1;
    int found=-1;
    Boolean flag=false;
    for(int i=0;i<arr.length;i++)
     { 
    found=i;
    if(arr[i]==target) flag=true;
    break;
    }
 if(flag) System.out.println("target exist at index :"+found);
 else System.out.println("target do not exist !");
  }
 
}