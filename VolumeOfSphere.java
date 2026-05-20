
import java.util.Scanner;

public class VolumeOfSphere {
    public static void main(String[] args) {
        //volume of sphere is V=(4/3)*pi*r*r*r
        System.out.print("Enter radius of Sphere : ");
        Scanner sc = new Scanner(System.in);
        double r = sc.nextDouble();
        double V = (4/3)*(3.1415)*r*r*r;
        System.out.println("Voulme of Sphere is "+V);
        

        
    }
}
