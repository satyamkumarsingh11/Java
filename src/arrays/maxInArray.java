package arrays;

public class maxInArray {
    public static void main(String[] args) {
        // method 1
        int[] arr = {10,8,43,12,5,56,3,78};
        int n = arr.length;
        int mx = arr[0];
        for (int i=0; i<n ; i++) {
            if(arr[i]>mx) mx = arr[i];
        }
        System.out.println(mx);

        // method 2   (generic method)
//        int[] arr = {10,8,43,12,5,56,3};
//        int n = arr.length;
//        int mx = Integer.MIN_VALUE;
//        for (int i=0; i<n ; i++) {
//            mx = Math.max(arr[i],mx);
//        }
//        System.out.println(mx);
    }
}
