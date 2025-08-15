package PatternPrinting.numberBridge;

import java.util.Scanner;

public class starDiamond {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n :");
        int n = sc.nextInt();

        //  pyramid
        int nsp = n - 1;
        int nst = 1;
        for (int i = 1; i <= n; i++) { //rows
            for (int j = 1; j <= nsp; j++) { // spaces
                System.out.print(" " + " ");
            }
            for (int j = 1; j <= nst; j++) { // stars
                System.out.print("*" + " ");
            }
            nsp--;
            nst += 2;
            System.out.println();

        }
        //  reverse pyramid
        nsp = 1;
        nst = nst - 4;
        for (int i = 1; i <= n - 1; i++) { //rows
            for (int j = 1; j <= nsp; j++) { // spaces
                System.out.print(" " + " ");
            }
            for (int j = 1; j <= nst; j++) { // stars
                System.out.print("*" + " ");
            }
            nsp++;
            nst -= 2;
            System.out.println();

        }
    }
}
