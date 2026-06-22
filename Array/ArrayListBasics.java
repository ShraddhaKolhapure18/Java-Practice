import java.util.ArrayList;
import java.util.Collections;
public class ArrayListBasics{
  public static void main(String []args){
   ArrayList<Integer> arr= new ArrayList<>();
   arr.add(17);
   arr.add(18);
   arr.add(7);
   arr.add(8);

//System.out.print(arr.get(0));
//System.out.print(arr.get(1));
System.out.print(arr);
Collections.reverse(arr);
System.out.println(" ");
System.out.print(arr);
  }
}