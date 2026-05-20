import java.util.Scanner;
public class Isinteger {
    public static void main(String []args)
    {
        System.out.print("Enter number : ");
        Scanner sc = new Scanner(System.in);
        double n = sc.nextDouble();
        int x = (int)n;
        if(n-x>0){System.out.println("Number is not integer");}
        else{System.out.println("Number is integer");}
    }
}
