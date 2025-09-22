import java.util.Arrays;

public class arrayRotate {
    
    public static void reverse(int nums[], int start,int end){
        while(start<end){
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }

    public static void rotate(int nums[], int k){
        int n=nums.length;
        k=k%n;
        reverse(nums,0,n-1); // reverse the whole array
        reverse(nums,0,k-1); // reverse the first k elements
        reverse(nums,k,n-1); // reverse the rest of the array
    }
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5};
        int k=3; // rotate 3 times
        System.out.println("array before rotation:"+Arrays.toString(nums));
               rotate(nums, k);
        System.out.println("array after rotation:"+Arrays.toString(nums));
    }
}
