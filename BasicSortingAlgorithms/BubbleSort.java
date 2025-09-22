//Time Complexity:
// Worst & Average: O(n²)
public class BubbleSort {
    public static void BubbleSortAlgorithm(int arr[]){
        for(int turn=0;turn<arr.length - 1; turn++){ // number of turns
            for(int j = 0; j<arr.length - 1 - turn; j++){ // number of comparisons
                if(arr[j] > arr[j+1]){  // if the current element is greater than the next one
                    int temp = arr[j];  // swap them
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }    
    public static void main(String[] args) {
        int[] arr = {32,65, 12,25, 22};
        System.out.println("original array:");
        for(int num : arr){  // print array
            System.out.print(num + " ");
        }
        BubbleSortAlgorithm(arr);
        System.out.println("\narray after sort:");
        for(int num:arr){  // print array
            System.out.print(num + " ");
        }
    }
}
