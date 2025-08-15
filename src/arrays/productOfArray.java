package arrays;

public class productOfArray {
    public static void main(String[] args) {
        int[] arr = {2,4,6,8};
        int mul = 1;
        for(int i=0; i<arr.length; i++){
            mul*=arr[i];
        }
        System.out.println(mul);
    }
}
