package arrays;

public class copyOfArray {
    public static void main(String[] args) {
        int[] arr = {30,10,40,20,15,25};
        for(int ele : arr) {
            System.out.print(ele + " ");
        }

            System.out.println();

            int[] num = arr; // shallow copy
            for(int i=0;i<num.length;i++) {
                System.out.print(num[i]+ " ");
            }
    }
}
