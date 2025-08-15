package Loops;

import java.util.Scanner;

public class tableOfN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Table of: ");
        int n = sc.nextInt();

        for(int i=n;i<=10*n;i+=n){
            System.out.println(i);
        }
    }
}
