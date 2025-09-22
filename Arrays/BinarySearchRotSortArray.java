public class BinarySearchRotSortArray {
    public static int binarySearchSortedRotated(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        while(low<=high){
            int mid = (low+high)/2;
            int midnum = arr[mid];
            if(target == midnum){
                return mid;
            }

            //check which half is sorted
            //left half is sorted
            if(arr[low]<=midnum){
                if(arr[low]<=target && target<=midnum){
                    high = mid - 1;
                }else{
                    low = mid + 1;
                }
            } 
            //right half is sorted
            else{
                if(midnum <= target && target<=arr[high]){
                    low = mid + 1;
                }else{
                    high = mid - 1;
                }
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int [] arr = {4,5,6,7,0,1,2};
        int target = 1;
        System.out.println("Index of "+target+" is "+binarySearchSortedRotated(arr, target));
    }
}
