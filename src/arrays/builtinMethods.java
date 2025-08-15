package arrays;

import java.util.Arrays;

public class builtinMethods {
    public static void main(String[] args) {
        int[] arr = {30,10,40,20,15,25};
        for(int i=0;i< arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        Arrays.sort(arr);
        System.out.println();
        for(int i=0;i< arr.length;i++) {
            System.out.print(arr[i] + " ");
        }

        // for each loop
//        int[] arr = {30,10,40,20,15,25};
//        for(int ele : arr){
//            System.out.print(ele+" ");
//        }
//        Arrays.sort(arr);
//        System.out.println();
//        for(int ele : arr) {
//            System.out.print(ele + " ");
//        }
    }
}
