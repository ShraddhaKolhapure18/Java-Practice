import java.util.Scanner;
public class Arrayofdiffdatatypes{
//array can be of string, char, float, int
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);

 double [] arr1 = new double[5];
 int d1=arr1.length;
 System.out.print("Enter elemnts of array: ");
 for(int i=0; i<d1; i++){
   arr1[i] =sc.nextInt();
 }
for(int i=0; i<d1; i++){
   System.out.println(arr1[i]);
 }

}
}