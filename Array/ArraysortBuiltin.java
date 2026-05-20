import java.util.Arrays;
public class ArraysortBuiltin {
    public static void main(String[] args)
    {
        int[] arr ={1,-2,9,0,5};
        print(arr);
        Arrays.sort(arr);
        print(arr);
    }

    public static void print(int[] arr){
        int n=arr.length;
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println(" ");
 
    }
    
}
