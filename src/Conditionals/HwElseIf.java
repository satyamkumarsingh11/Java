package Conditionals;

import java.util.Scanner;

public class HwElseIf {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter x quadrant");
        int x = sc.nextInt();
        System.out.println("Enter y quadrant");
        int y = sc.nextInt();

        if(x==0 && y==0) System.out.println("Origin");
        else if(x>0 && y==0) System.out.println("X axis");
        else if(x==0 && y>0) System.out.println("Y axis");
        else if(x>0 && y>0) System.out.println("1st Quadrant");
        else if(x<0 && y>0) System.out.println("2nd Quadrant");
        else if(x<0 && y<0) System.out.println("3rd Quadrant");
        else System.out.println("4th Quadrant");

    }
}
