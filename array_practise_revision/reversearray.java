
public class reversearray {
    public static void revArray(int nums[]){
        int low = 0;
        int high = nums.length-1;
        while(low<high){
            int temp = nums[low];
            nums[low] = nums[high];
            nums[high] = temp;
            low++;
            high--;
        }
    }
    public static void main(String[] args) {
        int nums[] = {1,2,3,4,5};
        System.out.println("original array:");
        for(int num:nums){
            System.out.print(num+" ");
        }
        revArray(nums);
        System.out.print("\n reversed array: ");
        for(int num:nums){
            System.out.print(num+" ");
        }
    }
}
