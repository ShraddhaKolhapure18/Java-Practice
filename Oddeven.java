import java.util.Scanner;
public class Oddeven {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number to check even or odd : ");
        int n = sc.nextInt();
        System.out.println("you have entered : "+n);
        if(n%2==0){
            System.out.println("number is even !");
        }
        else{
            System.out.println("number is odd ");
        }
    }
    
}
