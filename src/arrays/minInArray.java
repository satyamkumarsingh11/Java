package arrays;

public class minInArray {
    public static void main(String[] args) {
        int[] arr = {10,8,43,12,5,56,3,-1,-4,-6};
        int n = arr.length;
        int mn = Integer.MAX_VALUE;
        for (int i=0; i<n ; i++) {
            mn = Math.min(mn,arr[i]);
        }
        System.out.println(mn);


    }
}
