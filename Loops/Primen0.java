import java.util.Scanner;
public class Primen0 {
    public static void main(String[] args) {
        boolean flag=true;
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        for(int i=2;i<=n-1;i++){
        if(n%i==0){
            flag= false;
            break;
        }
            
        }
        if(n==1) System.out.println("No is neighter Composite nor prime ");
        else if(flag==false) {
            System.out.println("Composite no");
        }
        else{
            System.out.println("Prime number");
        }

        }
    }

