
public class linearSearch {
    public static int LinearSearch(int nums[], int target) {
        for(int i=0;i<nums.length;i++){
            if(nums[i] == target){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int nums[] = {1,2,3,4,5,6};
        int target = 7;
        int index = LinearSearch(nums, target);
        if(index==-1){
                        System.out.println("Element is not present in array");

        }else{
                        System.out.println("Element is present at index " + index);

        }
    }
}
