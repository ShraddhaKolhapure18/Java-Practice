import java.util.Scanner;
public class ScannerClass {
    
    public static void main(String[] args) {
        System.out.println("Enter your age:");
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt(); //sc.nextInt()=integer, sc.next()=one word, sc.nextLine()=setaence, sc.float()=float
        System.out.println("Your age is: " + age);
        // System.out.println("Enter your name :");
        // Scanner name= new Scanner(System.in);
        // string Name=name.next();

    }
}
