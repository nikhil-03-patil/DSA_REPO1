
public class dutchNatnlFlag {
    public static void sort012(int nums[]){
        int low=0, mid = 0, high = nums.length-1;
        while(mid<=high){
            if(nums[mid] == 2){
                int temp = nums[low];
                nums[low] = nums[mid];
                nums[mid] = temp;
                low++;
                mid++;
            }else if(nums[mid] == 1){
                mid++;
            }else{
                int temp = nums[mid];
                nums[mid] = nums[high];
                nums[high] = temp;
                high--;
            }
        }
    }
    public static void main(String[] args) {
        int nums[] = {2,0,2,1,1,0};
        System.out.println("array before sort");
        for(int num:nums){
            System.out.print(num+" ");
        }
        sort012(nums);
        System.out.print("\n array after sort:");
        for(int num:nums){
            System.out.print(num+" ");
        }
    }
}
