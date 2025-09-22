
public class min_max_element {
    
    public static int minMax(int nums[]){
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            if(max<nums[i]){
                max = nums[i];
            }
            if(min>nums[i]){
                min = nums[i];
            }
        }
        System.out.println("min element in array is:"+min);
        return max;
    }
    public static void main(String[] args) {
        int nums[] = {2,4,5,6,1,8};
        int result = minMax(nums);
        System.out.println("max element in array is:"+result);
    }
}
