package Test;

import java.util.Scanner;

public class arithmeticOperation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number :");
        int a = sc.nextInt();
        System.out.println("Enter number :");
        int b = sc.nextInt();

        System.out.println("Enter operator :");
        char op = sc.next().charAt(0);
        int c = (int)op;

        if(op=='+')System.out.println(a+b);
        if(op=='-')System.out.println(a-b);
        if(op=='*')System.out.println(a*b);
        if(op=='/')System.out.println(a/b);

    }
}
