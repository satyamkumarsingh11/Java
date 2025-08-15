package Test;

import java.util.Scanner;

public class area {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter side :");
        int s = sc.nextInt();
        System.out.println("Enter radius :");
        int r = sc.nextInt();
        double pi = 3.14;

        int a = s*s;
        double b = pi*r*r;
        System.out.print("Square area :");
        System.out.println(a);
        System.out.print("Circle area :");
        System.out.println(b);

        if(a>b) {
            System.out.print("Square has greater area:");
            System.out.println(a - b);
        }
        else {
            System.out.println("Circle has greater area");
            System.out.println(b - a);
        }
        }

}
