
public class bubbleSort {
    public static void bubSort(int nums[]){
        for(int i=0;i<nums.length;i++){
            for(int j=0;j<nums.length-1;j++){
                if(nums[j]>nums[j+1]){  // to sort in descending order, change the sign
                    int temp = nums[j];
                    nums[j] = nums[j+1];
                    nums[j+1] = temp;
                }
            }
        }
    }
    public static void main(String[] args) {
        int[] nums = {64,34,25,12,22,11,90};
        System.out.println("Original array: ");
        for(int num:nums){
            System.out.print(num+" ");
        }
        bubSort(nums);
        System.out.println("\nSorted array: ");
        for(int num:nums){  
            System.out.print(num+" ");
    }    
}
}