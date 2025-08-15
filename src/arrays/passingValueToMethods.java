package arrays;

public class passingValueToMethods {
    public static void main(String[] args) {

        // pass by reference happens when array passed to functions
        int[] arr = {10, 20, 30, 40};
        System.out.println(arr[0]);
        change(arr);
        System.out.println(arr[0]);
    }

    public static void change(int[] x){
        x[0] = 90;
    }
}
