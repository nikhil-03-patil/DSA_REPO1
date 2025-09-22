
public class kadanesAlgorithm {
    public static int maxSubArraySum(int nums[]){
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            currSum = currSum + nums[i];
            maxSum = Math.max(maxSum, currSum);

            if (currSum < 0) {
                currSum = 0;
            }
        }
        return maxSum;
    }
    public static void main(String[] args) {
        int nums[] = {5, -3, 4, -1, 2, -6, 3, 1};
        System.out.println(maxSubArraySum(nums));
    }
}
