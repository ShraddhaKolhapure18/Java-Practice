import java.util.Scanner;
public class Absolutevalue {
    public static void main(String []args)
    {
      System.out.print("Enter Number: "); 
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      // if(n>0){
      //   System.out.print("Absolute value is :");
      //    System.out.println(n);}
      // else if(n==0) { 
      //   System.out.println("number is 0");
      // }
      // else {
      //   System.out.print("Absolute value is :");
      //   System.out.println(-n);
      // }
      //another way to solve is =
    
      if(n<0) n= -n;
      System.out.print("Absolute value is : ");
      System.out.println(n);
    }
}
