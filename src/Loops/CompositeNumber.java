package Loops;

import java.util.Scanner;

public class CompositeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n :");

        int n = sc.nextInt();

     //  Break keyword using here in this code....

        int x = 0; // 0 means prime
        for(int i=2; i<=n-1; i++){
            if(n%i==0) { // 'i' is a factor of 'n'
                System.out.println("Composite number");
                x = 1; // 1 means composite
                break;
            }
        }
        if(n==1) System.out.println("Neither Prime nor Composite");
        else if(x==0) System.out.println("Prime number");
    }
}
