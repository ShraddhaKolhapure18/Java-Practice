import java.util.Scanner;
public class Powe {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Base no :");
        int a = sc.nextInt();
        System.out.print("Enter power:");
        int b = sc.nextInt();
        int power=1;
        for(int i=1;i<=b;i++){
            power*=a;
        }
        System.out.println("power is "+power);
        sc.close();
    }
}
