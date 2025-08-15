package arrays;

import java.util.ArrayList;

public class basicsOfArraylist2 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        System.out.println(list+" "+list.size());
        list.add(20);
        System.out.println(list+" "+list.size());
        list.add(22);
        System.out.println(list+" "+list.size());
        list.add(24);
        System.out.println(list+" "+list.size());
        list.add(26);
        System.out.println(list+" "+list.size());
        list.add(28);
        System.out.println(list+" "+list.size());

        list.remove(2);   // remove element
        System.out.println(list+" "+list.size());


    }
}
