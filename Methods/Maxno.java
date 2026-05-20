import java.util.Scanner;
public class Maxno {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter First no :");
        int a= sc.nextInt();
        System.out.print("Enter Second no :");
        int b= sc.nextInt();
         System.out.print("Enter Third no :");
        int c= sc.nextInt();
        System.out.println("Maximum no is:" +Math.max(a, Math.max(b,c)));

    }
    
}
