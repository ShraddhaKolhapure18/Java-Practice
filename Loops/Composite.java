import java.util.Scanner;
public class Composite {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number :");
        int n = sc.nextInt();
        // //how many factors are there that much we are getting no is composite so use break 
        // for(int i=2; i<=n-1;i++){
        //     if(n%i==0){
        //         System.out.println("Composite Number ");
        //        // System.out.println("composite Number "+i+" this is factor"); added my own
        //     }
        // }
        for(int i=2;i<=n-1;i++){
            if(n%i==0){
                System.out.println("Composite Number ");
                break;
            }
        }
    }
}
