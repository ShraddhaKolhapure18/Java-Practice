import java.util.Scanner;
class Smallalphabatprint 
{ 
  public static void main(String[] args)
  {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter no of Rows: ");
    int n =sc.nextInt();
    System.out.print("Enter no of coloumbs: ");
    int m =sc.nextInt();  
    for(int i=1;i<=n;i++)
    {
      for(int j=1;j<=m;j++)
       {
         System.out.print((char)(j+96)+" ");
       }
       System.out.println();
    }
  }

}