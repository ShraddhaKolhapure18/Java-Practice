import java.util.Arrays;
public class ShallowDeep {
    public static void main(String[] args) {
        //shallow copy
        int[] arr={1,2,3,4,5};
        int[] x =arr;
        x[0]=20;
        System.out.println(arr[0]);

        //Deep copy 
        int[] y ={2,5,7,4};
        int[] n = Arrays.copyOf(y,y.length);
        n[0] =45;
        System.out.println(y[0]);
    }
}
