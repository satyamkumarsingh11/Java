package PatternPrinting.compositePatterns;

import java.util.Scanner;

public class numberTriangleVerticallyFlippedComposite {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n :");
        int n = sc.nextInt();

        for(int i=1;i<=n;i++) { //rows
            for(int j=1;j<=n-i;j++){ //spaces
                System.out.print("  ");
            }
            for(int j=1;j<=i;j++) { // numbers
                System.out.print(j+" ");
            }
            System.out.println();


        }
    }
}
