
public class binarySearch {
    
    public static int binSearch(int nums[], int target){
        int low=0, high=nums.length-1;
        while(low<=high){
            int mid = low+high/2;
            int midnum = nums[mid];
            if(target == midnum){
                return mid;
            }
            if(target < midnum){
                high = mid - 1;
            }else{
                low = mid+1;
            }
        }
                    return -1;

    }
    public static void main(String[] args) {
        int nums[] = {2,4,6,8,9,10};
        int target = 15;
        int result = binSearch(nums, target);
        System.out.println("element is present at:"+ result);
    }
}
