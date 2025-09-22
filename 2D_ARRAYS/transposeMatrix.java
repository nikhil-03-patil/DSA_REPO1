import java.util.*;
public class transposeMatrix { 
    public static void main(String[] args) {
       
        int rows = 3;
        int cols = 2;
        int arr[][] = {
            {1,2},
            {4,5},
            {7,8}
        };
         //printing original matrix
        System.out.println("original matrix:");
        for(int i=0;i<rows;i++){
        for(int j=0;j<cols;j++){
            System.out.print(arr[i][j]+" ");
        }
        System.out.println();
    }
     //transpose logic
        int transpose[][] = new int[cols][rows];
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                transpose[j][i] = arr[i][j];
            }
        }
        
        //printing transpose matrix
        System.out.println("transpose matrix:");
        for(int i=0;i<cols;i++){
            for(int j=0;j<rows;j++){
                System.out.print(transpose[i][j] + " ");
            }
            System.out.println();
        }

    }
}