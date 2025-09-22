// BRUTE FORCE APPROACH IN FINDING MAXIMUM SUB ARRAY SUM AND ALSO THE SUM OF SUB ARRAYS ELEMENTS.
import java.util.Arrays;
public class subArray {
    public static int SubArr(int numbers[]){

       int totalsubArrays = 0;
       int sum = 0;
       int maxSum = Integer.MIN_VALUE;
        for(int i=0;i<numbers.length;i++){ // loop through the array to get start index
            int start = i;
            for(int j=i; j<numbers.length;j++){ // loop through the array to get end index
                int end = j;
                sum = 0;
                for(int k=start;k<=end;k++){   // to print the sub array
                    System.out.print(numbers[k]+" ");  // subarray
                    sum = sum+numbers[k]; // sum of sub array
                }
                 totalsubArrays++;
                System.out.println(" sum of sub array: " + sum); // sum of sub array
                if(maxSum < sum){
                    maxSum = sum;
                }
                sum = 0; // reset sum for next sub array

                
                System.out.println();

            }
            System.out.println();

        }
         System.out.println("total sub arrays:" + totalsubArrays);
         return maxSum;
    }

    public static void main(String[] args) {
        int numbers[] = {2,4,6,8,10};
        System.out.println("maximum sub arr sum is:"+SubArr(numbers));
    }
}
