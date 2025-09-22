
public class diagonalSumOptimisedApproach {
    public static int diagonalSum(int[][] arr) {
        int n= arr.length;
        int sum = 0;
        for(int i=0;i<n;i++){
            //pd
            sum+= arr[i][i]; // diagonal from top left to bottom right, where i == j

            //sd
            if(i != n-1-i){  // The check i != n - 1 - i ensures that the center element is not double-counted 
                             //in case of odd-sized matrices (like 3×3), where the middle element belongs to both diagonals
                sum+= arr[i][n-i-1];
            }
        }
        return sum;
    }
    public static void main(String[] args) {
        int arr[][] = {
            {1,2,3,4},
            {5,6,7,8},
            {9,10,11,12},
            {13,14,15,16}
        };
        System.out.println("sum is:"+diagonalSum(arr));
    }
}
