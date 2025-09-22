
public class BinSearchRotatedSortArr {
    public static int binarySearchrot(int nums[], int target){
        int start = 0, end = nums.length-1;
        while(start <= end){
            int mid = (start+end)/2;
            int midnum = nums[mid];
            if(target == midnum){
                return mid;
            }

            //check if left half is sorted
            if(nums[start] <= midnum){
                if(nums[start] <= target && target<=midnum){
                    end = mid - 1;
                }else{
                    start = mid + 1;
                }
            }
            //check if right half is sorted
            else{
                if(midnum<=target && target<=nums[end]){
                    start = mid + 1;
                }else{
                    end = mid - 1;
                }
            }
        }
        return -1;
    }
    
    public static void main(String[] args) {
        int nums[] = {4,5,6,7,0,1,2};
        int target = 0;
        System.out.println("element "+target+" is present at index:"+binarySearchrot(nums, target));
    }
}
