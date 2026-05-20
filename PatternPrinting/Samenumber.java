import java.util.Scanner;
class Samenumber
{
   public static void main(String[] args)
   {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter number of Rows: ");
      int n = sc.nextInt();
      System.out.println("Enter number of coloumbs");
      int m = sc.nextInt();
      for(int i=1;i<=n;i++)
        {
           for(int j=1;i<=n;j++)
              {
                 System.out.print(i);
              }
                 System.out.println(" ");

        }


   }

}