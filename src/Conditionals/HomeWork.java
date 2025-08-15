package Conditionals;

import java.util.Scanner;

public class HomeWork {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("length :");
        int l = sc.nextInt();
        System.out.print("breadth :");
        int b = sc.nextInt();
        int a = l * b;
        System.out.print("a is :");

        System.out.println(a);

        int p = 2 * (l + b);
        System.out.print("p is :");
        System.out.println(p);

        if (a > p) {
            System.out.print("a is greater by ");
            System.out.println(a - p);
        }
        else {
            System.out.println("p is greater by ");
            System.out.println(p-a);
        }
    }
}
