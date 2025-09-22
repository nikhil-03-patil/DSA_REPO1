//BRUTE FORCE METHOD FOR FINDING MAX SUBARRAY SUM
public class maxSubArr {
    public static int maxSubarrSum(int numbers[]){
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;
        for(int i=0;i<numbers.length;i++){
            int start = i;
            for(int j=i;j<numbers.length;j++){
                int end = j;
                currSum = 0;
                for(int k = start;k<=end;k++){
                    currSum = currSum + numbers[k];
                }
                System.out.println(currSum);
                if(maxSum<currSum){
                    maxSum = currSum;
                }
                System.out.println();
            }
        }
        return maxSum;
    }
    public static void main(String[] args) {
        int numbers[] = {2,4,6,8,10};
        System.out.println("-----BRUTE FORCE METHOD TO FIND MAX SUB ARR SUM OF AN ARRAY-----");
        System.out.println("Maximum Subarray Sum is: "+maxSubarrSum(numbers));
    }
}
