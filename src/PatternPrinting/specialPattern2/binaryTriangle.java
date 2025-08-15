package PatternPrinting.specialPattern2;

import java.util.Scanner;

public class binaryTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n :");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) { //rows
            for (int j = 1; j <= i; j++) { //columns
                // Method - 1
                if(i%2==1){
                    if(j%2==1)  System.out.print("1 ");
                    else  System.out.print("0 ");
                }
                else{  // i % 2 == 0
                    if(j%2==0)  System.out.print("1 ");
                    else System.out.print("0 ");

                }

                // Method - 2
//                if((i+j)%2==0) System.out.print("1 ");
//                else System.out.print("0 ");
            }
            System.out.println();
        }
    }
}
