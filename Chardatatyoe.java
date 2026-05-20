
public class Chardatatyoe {
    public static void main(String[] args) {
        char ch = 'a';
        System.out.print("printing charachter : ");
        System.out.println(ch);

    //ASCII value of a=97 b=98,z=122, A=65,Z=90,0=48
    
    char a = 'A';
    int b = a; // such type of printing ASCII value is known as implicite typecasting
    System.out.print("implicitly printing ASCII value ");
    System.out.println(b);

    int c = (int)a;
    System.out.print("Explicitly printing ASCII value ");
    System.out.println(c);

    // finding ASCII value by adding 0
    System.out.print("Printing ASCII value by adding 0 ");
    System.out.println(a+0);

    //integer to charchter
    int m = 65;
    char var = (char)m;
    System.out.println("char having 65 ASCII value is "+var);
    
    //ASCII value of blank space 
    char bl = ' ';
    int yl= (int)bl;
     System.out.println("ASCII value of blank space  is "+yl);
    }
}
