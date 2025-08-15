package arrays;

public class secondLargestInArray {
    public static void main(String[] args) {
        int[] arr = {10,8,43,12,5,56,3,48};
        int n = arr.length;
        int mx = Integer.MIN_VALUE;
        for (int i=0; i<n ; i++) {
            mx = Math.max(arr[i],mx);
        }
        int smx = Integer.MIN_VALUE;
        for (int i=0; i<n ; i++) {
           // if(arr[i]!=mx && arr[i]>smx) smx = arr[i];
                if(arr[i] != mx)
                    smx = Math.max(arr[i],smx);
        }
        System.out.println(mx);
        System.out.println(smx);
    }
}
