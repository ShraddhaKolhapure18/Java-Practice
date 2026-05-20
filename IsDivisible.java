import java.util.Scanner;
public class IsDivisible{
    public static void main(String []args)
    {
        System.out.print("Enter number : ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n%3==0 && n%5 ==0) System.out.println("Number is divisible by 5 and 3");
        else if(n%3==0) System.out.println("Number is divissible by 3");
        else if(n%5==0) System.out.println("number is divisible by 5");
        else System.out.println("Number is not divisible by 5 and 3");

    }
}