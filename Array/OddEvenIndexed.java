public class OddEvenIndexed {
    // multiply odd indexed element by 2
    //add 10 to even indexed element
    public static void main(String[] args) {
        int[] arr={1,2,3,45,6,5,7,8};
        int n=arr.length;
        for(int i=0;i<n;i++){
            if(arr[i]%2!=0) System.out.print(arr[i]*2+" ");
            else{
                System.out.println((arr[i]+10)+" ");
            }
        }
    }
}
