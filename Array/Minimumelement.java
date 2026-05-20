public class Minimumelement {

    public static void main(String[] args)
    {
        int[] arr = {1,23,4,56,6,7};

        int minimum = arr[0];

        int n = arr.length;

        for(int i = 0; i < n; i++)
        {
            if(arr[i] < minimum)
            {
                minimum = arr[i];
            }
        }

        System.out.println("Minimum element in Array is: " + minimum);
    }
}