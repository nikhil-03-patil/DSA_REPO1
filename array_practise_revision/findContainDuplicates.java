import java.util.Arrays;

public class findContainDuplicates {
    public static boolean duplicates(int nums[]){
        Arrays.sort(nums);
        for(int i=1;i<nums.length;i++){
            if(nums[i] == nums[i-1]){
                System.out.println("duplicate element is:"+nums[i]);
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int nums[] = {3,2,1,3,4};
        System.out.println(duplicates(nums));
    }
}
