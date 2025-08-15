package arrays;

public class initializeArray {
    public static void main(String[] args) {

        // easy initialization
        int[] arr = {10,20,30,40,50,60,3,4,5,6,3,4,4,4,5,7,8,5,8,8,8,8,9};

        int n = arr.length; // length operator
        System.out.println(n);
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
