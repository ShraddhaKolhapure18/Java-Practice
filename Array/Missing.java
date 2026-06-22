//Missing Element 
public class Missing{
  public static void main(String []args){
  int arr[]={1,2,4,5};
  int n= arr.length+1;
  
  int Totalsum=n*(n+1)/2;
  int Arraysum=0;
  
  //For each loop

  for(int ele : arr){
    Arraysum +=ele;
  }
 System.out.println("Missig element is :"+(Totalsum-Arraysum));
 }
}