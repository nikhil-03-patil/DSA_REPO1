
public class selectionSort {
    public static int selectSort(int[] nums, int k){
        int minPos = 0;
        int swap=0;
        for(int i=0;i<nums.length;i++){
        //for(int i=0;i<k;i++){  // for kth element either small/large
            minPos = i;
            for(int j=i+1;j<nums.length;j++){
                if(nums[minPos] > nums[j]){
                    minPos = j;
                }
            }
            if(minPos!=i){
            int temp = nums[i];
            nums[i] = nums[minPos];
            nums[minPos] = temp;
            swap++;
            }
        }
        System.out.println("Number of swaps: "+swap);
        return nums[k-1]; // return the kth smallest number
    }
    public static void main(String[] args) {
        int nums[] = {64, 34, 25, 12, 22, 11};
        int k=1;
        System.out.println(selectSort(nums,k));
        //System.out.println("partial sorted array:");
                for(int num:nums){
            System.out.print(num+" ");
        }
    }
}
