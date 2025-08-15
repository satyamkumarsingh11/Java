package arrays;

import java.util.ArrayList;

public class basicsOfArraylist {
    public static void main(String[] args) {
//        int[] arr = {1,2,3};
//        double[] brr = {3.14,2.12,5.6};

        ArrayList<Integer> arr = new ArrayList<>(6);
        arr.add(0,10);
        arr.add(1,10);
        arr.add(2,30);
        arr.add(3,40);
        arr.add(4,50);
        arr.add(5,60);
        System.out.println(arr.get(0));

//        for(int i=0;i<arr.size();i++){
//            System.out.print(arr.get(i)+" ");
//        }
        System.out.println(arr);
        System.out.println(arr.size());
        arr.set(2,300);    // modify element
        System.out.println(arr);

        arr.add(6,80);  //push back element
        arr.add(90);             //push back element

        System.out.println(arr.size());
        System.out.println(arr);

    }
}
