import java.util.Scanner;
public class Profitloss {
    /**
     * @param args
     */
    public static void main(String []args)
    {
        System.out.print("Enter Cost price : ");
        Scanner  sc = new Scanner(System.in);
        double cp = sc.nextDouble();
        System.out.print("Enter selling price : ");
        double sp = sc.nextDouble();
        if(sp>cp)
        {
            double n = sp-cp;
            System.out.println("Seller has made profit of "+n);
        }
        else if(cp==sp){
            System.out.println("No profit No loss");
        }
        else 
        {
            double m=cp-sp;
            System.out.println("Seller has made loss of : "+m);
        }
        
    
    
    }
    
}
