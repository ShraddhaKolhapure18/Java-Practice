import java.util.Scanner;
public class Countdigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no");
        int n =sc.nextInt();
        // int cout =0;
        // while(n!=0){
        //     n/=10;
        //     cout++;
        //     }
        //     System.out.println("Number of digits are :"+cout);

        int count=0;
        for(; n!=0;n/=10){
            count++;
        }
        System.out.println(count);
    
    }

}
