import java.util.Scanner;

public class AreaOfCircle {
    public static void main(String[] args) {
        //Area=pi*r*r
        System.out.print("Enter Radius of circle =");
        Scanner sc = new Scanner(System.in);
        double r = sc.nextDouble();
       
        double a = 3.14*r*r;
        System.out.println("Area of Circle is :"+a);
    }
}
