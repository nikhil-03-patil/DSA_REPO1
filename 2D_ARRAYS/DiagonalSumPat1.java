// time complexity: O(n^2)
public class DiagonalSumPat1 {
    public static void diagonalSum1(int arr[][]){
        int n = arr.length;
        int sum=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<arr.length;j++){
                if(i == j){
                    sum = sum + arr[i][j];
                }

                else if(i + j == n-1){
                    sum+= arr[i][j];
                }
            }
        }
        System.out.println(sum);
    }
    public static void main(String[] args) {
        int arr[][] = {
            {1,2,3,4},
            {5,6,7,8},
            {9,10,11,12},
            {13,14,15,16}
        };
        diagonalSum1(arr);
    }
}
