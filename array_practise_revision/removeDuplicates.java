
public class removeDuplicates {
    public static int duplicates(int nums[], int k){
    int count = 0;
    for(int i=0;i<nums.length;i++){
        if(nums[i] == k){
            continue;
        }else{
            nums[count++] = nums[i];
        }
    }
    return count;
    }
    
    public static void main(String[] args) {
        int[] nums = {1, 2, 2, 3, 4};
        int k = 2;
        int newArr = duplicates(nums, k);
        System.out.println(newArr);
        for(int i=0;i<newArr;i++){
            System.out.print(nums[i] + " ");
        }
    }
}
