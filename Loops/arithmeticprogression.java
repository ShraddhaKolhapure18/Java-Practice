public class arithmeticprogression {
    public static void main(String[] args) {
        // //Ap=2,5,8,11
        // System.out.print("Enter N:");
        // Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt();
        // for(int i=2; i<=(3*n-1); i+=3){
        //     System.out.println(i);
        // }
        //another way to print ap is 
        int a=2; int d=3;
        for(int i=1;i<=10;i++){
            System.out.println(a);
            a=a+d;
        }
    }
}
