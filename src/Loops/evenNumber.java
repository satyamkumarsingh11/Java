package Loops;

public class evenNumber {
    public static void main(String[] args) {
        // not good code -> 100 rounds
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) System.out.println(i);

            // better code -> 50 round
            //for(int i=2;i<=100;i+=2){
            //System.out.println(i);
            //}
        }

        // rounds/iterations = number of times 'i' changes its value
    }
}

