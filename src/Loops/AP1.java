package Loops;

import java.util.Scanner;

public class AP1 {


    // AP using formula
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n :");
        int n = sc.nextInt();

        for(int i=4;i<=3*n+1;i+=3){
            System.out.println(i);
        }
    }
}


    // AP without using formula
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter n :");
//        int n = sc.nextInt();
//
//        int a = 2, d = 3;
//        for (int i = 1; i <= n; i++) {
//            System.out.println(a);
//            a += d;
//        }
//
//    }
//}

//    int a = 5, d = -4;
//    for (int i = 1; i <= n; i++) {
//        System.out.println(a);
//        a += d;
//    }
//
//}
//}