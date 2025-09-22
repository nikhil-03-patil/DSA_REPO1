
public class insertSort {
    public static void insertionSort(int nums[]){
       // int curr=0;
       int totalShift = 0;
        for(int i=1;i<nums.length;i++){
            int curr = nums[i];
            int prev = i-1;
            while(prev>=0 && nums[prev]>curr){ // if sorting in descending order change sign after &&
                nums[prev+1] = nums[prev];
                prev--;
                totalShift++;

            }
            //insert logic
            nums[prev+1] = curr;
        }
        System.out.println("Total number of shifts: "+totalShift);
    }
    public static void main(String[] args) {
    int nums[] = {5, 2, 8, 1, 9};
        insertionSort(nums);
        for(int num:nums){
            System.out.print(num+" ");
        }
}
}
