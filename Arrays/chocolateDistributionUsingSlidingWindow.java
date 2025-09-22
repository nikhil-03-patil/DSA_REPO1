import java.util.Arrays;

public class chocolateDistributionUsingSlidingWindow {
    public static int slidiignWindowCD(int arr[], int m){
        int n = arr.length;
        int minDiff = Integer.MAX_VALUE;
        Arrays.sort(arr);

        for(int i=0; i+m-1<n;i++){
            int diff = arr[i+m-1] - arr[i]; // calculate the difference between the last and first element of the window
            minDiff = Math.min(minDiff, diff);
        }
        return minDiff;
    }
    public static void main(String[] args) {
        int[] arr = {6,8,21,11,90,49} ;
        int m = 4;
        System.out.println("chocolates to be distributed:" + slidiignWindowCD(arr, m));
    }
}
