import java.util.Scanner;
public class Fourdigitno {
    public static void main(String []args)
    {
        System.out.print("Enter number :");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n>999 && n<10000){
            System.out.println("Number is of four digit");
        }
        else System.out.println("Number is not four digit");

    }
}
