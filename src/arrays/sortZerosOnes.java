package arrays;

public class sortZerosOnes {
    public static void main(String[] args) {
        int[] arr = {0,1,0,0,1,1};
        int n = arr.length;
        // method-1
//        int noOfZeros = 0;
//        int noOfOnes = 0;
//        for (int i=0;i<=n-1;i++){
//            if(arr[i]==0) noOfZeros++;
//            else noOfOnes++;
//        }
//        System.out.println(noOfZeros);
//        System.out.println(noOfOnes);
//        for(int i=0;i<noOfZeros;i++){
//            arr[i] = 0;
//        }
//        for(int i=noOfZeros; i<n; i++){
//            arr[i] = 1;
//        }
//        for(int i=0;i<n;i++){
//            System.out.print(arr[i]+" ");
//        }

        // method-2 -> One pass solution
        int i=0;
        int j=n-1;
        while(i<j){
            if(arr[i]==0) i++;
            else if(arr[j]==1) j--;
            //if(i>j) break;
            else if(arr[i]==1 && arr[j]==0){
                arr[i] = 0;
                arr[j] = 1;
                i++;
                j--;
            }
        }
        for(int ele:arr){
            System.out.print(ele+" ");
        }
    }
}
