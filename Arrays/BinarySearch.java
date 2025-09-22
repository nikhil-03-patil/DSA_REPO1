public class BinarySearch {
    public static int binarySearch(int numbers[], int target){
        int low = 0, high = numbers.length - 1;
        while(low <= high){
            int mid = (low+high)/(2);
            int midnum = numbers[mid];
            if(target == midnum){
                return mid;
            }
            if(target < midnum){
                high = mid - 1;
            }else{
                low = mid + 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int numbers[] = {2,4,5,6,8,9,10};
        int target = 11;
        System.out.println("index of target is:" + binarySearch(numbers, target));
    }
}
