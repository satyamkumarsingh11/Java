package Loops;

public class oddNumber {
    public static void main(String[] args) {
        // bekar code -> 100 rounds
        for(int i=1;i<=100;i++){
            if(i%2==1) System.out.println(i);
        }

        // better code -> 50 round
        // for(int i=1;i<=100;i+=2){
        //System.out.println(i);
        //}
    }
}
