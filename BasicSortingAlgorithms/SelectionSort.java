public class SelectionSort {
    
    public static void selectSort(int arr[]){
        for(int i=0; i<arr.length - 1;i++){  // outer loop to traverse through the array. for turns
            int minPos = i;
            for(int j=i+1;j<arr.length;j++){  // inner loop to find the smallest element in the unsorted part of the array
                if(arr[minPos] > arr[j]){    // if the current element is smaller than the smallest element found so far
                    minPos = j;   // update the position of the smallest element
                }
            }
            //swap in outer loop
            int temp = arr[minPos];  // swap the smallest element with the first element of the unsorted part of the array
            arr[minPos] = arr[i];
            arr[i] = temp;
        }
    }
    public static void main(String[] args) {
        int[] arr = {34, 25,64, 22,12};
        System.out.println("array before sorting:");
        for(int num:arr){
            System.out.print(num+ " ");
        }

        selectSort(arr);
        System.out.println("\narray after sorting:");
        for(int num:arr){
            System.out.print(num+" ");
        }
    }
}
