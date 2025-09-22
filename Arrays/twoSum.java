public class twoSum {
    public static int TwoSumProblem(int nums[], int target){
        int currSum = 0;
        for(int i=0;i<nums.length;i++){
           for(int j=i+1;j<nums.length;j++){
            currSum = nums[i] + nums[j];
            if(currSum == target){
                System.out.println("target achieved with values:"+nums[i]+","+nums[j]);
                System.out.println("target achieved at indexes:"+i+","+j);
                return 0;
           }
            
        }
        
    }
System.out.println("target not achieved");
            return -1;    
}
    public static void main(String[] args) {
        int[] nums = {2, 11, 15};
        int target = 26;
        TwoSumProblem(nums, target);
    }
}
