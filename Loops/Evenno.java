import java.util.Scanner;
public class Evenno {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter no till which yoou want to print even no");
        int num =sc.nextInt();
    for(int i=1; i<=num;i++){
    if(i%2==0){
        System.out.println(i);
    }
    } //another way to minimize iteration 
    
    }
    
}
