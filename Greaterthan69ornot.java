import java.util.Scanner;
public class Greaterthan69ornot{
    public static void main(String []args)
    {
        System.out.println("Enter number : ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if(n>69) System.out.println("Number is greater than 69");
        else System.out.println("not greater than 69");
    }
}