
public class insertionSort {
    
    public static void insertSortAlgo(int arr[]){
        for(int i=1;i<arr.length;i++){
            int curr = arr[i];
            int prev = i-1;
            // for finding out the correct position of element.
            while(prev>=0 && arr[prev] > curr){  // for ascending order
                arr[prev+1] = arr[prev];
                prev--;
            } 
            //insertion
            arr[prev+1] = curr;
        }
    }
    public static void main(String[] args) {
        int arr[] = {5,4,2,1,3};
        System.out.println("--SELECTION SORT--");
        System.out.println("Before Sorting");
        for(int num: arr){
            System.out.print(num+" ");
        }
        insertSortAlgo(arr);
        System.out.println("\narray after sorting");
        for(int num: arr){
            System.out.print(num+" ");
        }
    }
}
