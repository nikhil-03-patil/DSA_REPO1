
public class LargestNumber {
    
    public static int getLargest(int numbers[]){
        int largest = Integer.MIN_VALUE; // Initialize with the smallest possible integer value -infinity
        int smallest = Integer.MAX_VALUE;// Initialize with the largest possible integer value  + infinity

        for(int i=0;i<numbers.length;i++){  // single loop is run so time complexity is O(n)
            if(largest < numbers[i]){   // if current number is larger than the largest number found so far
                largest = numbers[i];
            }
            if(smallest > numbers[i]){  // if current number is smaller than the smallest number found so far
                smallest = numbers[i];
            }
        }
            System.out.println("smallest number is: " + smallest);
        return largest;

    }

    public static void main(String[] args) {
        int [] numbers = {1,2,3,4,5,6};
        System.out.println("largest value is: " + getLargest(numbers));
    }
}
