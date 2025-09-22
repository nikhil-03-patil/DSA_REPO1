public class sumInRow {
    
    public static void main(String[] args) {
        int nums[][] = {
            {1,4,9},
            {11,4,3},
            {2,2,3}
        };
        int sum=0;
        int row=1;
            for(int i=0;i<nums.length;i++){ // loop through each row
                sum+=nums[row][i];
            }
            System.out.println("Sum of row "+row+" is "+sum);
        }
}

