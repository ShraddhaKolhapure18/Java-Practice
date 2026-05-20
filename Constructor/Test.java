public class Test {
    String name;
    int age;
    public void Display(){
        System.out.println("I am Display");
    }
    public static void main(String[] args) {
        Test t1 =new Test();
        t1.name="Shraddha";
        t1.age=20;
        t1.Display();
        System.out.println("Name is "+t1.name);
        System.out.println("age is"+t1.age);
    }
}
