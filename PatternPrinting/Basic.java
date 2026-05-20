import java.util.*;
class Basic{
    public static void main(String []args){
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter no of rows :");
      int n = sc.nextInt();
      System.out.print("Enter no of columbms :");
      int m = sc.nextInt();
      for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            System.out.print("*");
        }
        System.out.println( );
      }

    }
}