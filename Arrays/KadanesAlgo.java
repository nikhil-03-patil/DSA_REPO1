public class KadanesAlgo {
    public static void maxSumSubarr(int arr[]){
        int maxSum = Integer.MIN_VALUE;
        int currSum = 0; // Initialize currSum to 0

        for(int i=0;i<arr.length;i++){
            currSum = currSum + arr[i]; // Add current element to currSum
           
           
         maxSum = Math.max(maxSum, currSum);  // Update maxSum if currSum is greater or equal to maxSum
                                                // Enhancement for Negative-Only Arrays: 
                                                // This way, maxSum is updated before currSum is reset, preserving large negative values if needed.


                                                
            if(currSum < 0){  // If currSum becomes negative, reset it to 0
            currSum = 0;
        }
       // maxSum = Math.max(maxSum, currSum);  // Update maxSum if currSum is greater or equal to maxSum
    }
            System.out.println("max sum of sub arr:" + maxSum);
}
    public static void main(String[] args) {
        int arr[] = {5, -3, 4, -1, 2, -6, 3, 1};
        System.out.println("----KADANES ALGORITHM TO FIND MAXIMUM SUB ARR SUM----");
        maxSumSubarr(arr);
    }
}
