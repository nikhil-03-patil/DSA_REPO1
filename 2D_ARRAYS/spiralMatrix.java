
public class spiralMatrix {
    public static void printSpiralMatrix(int [][] matrix) {
        int startRow= 0;
        int startCol = 0;
        int endRow = matrix.length - 1;
        int endCol = matrix[0].length -1;

        while(startRow<=endRow && startCol<=endCol){   // loop till we have elements to print.
            //top
            for(int j=startCol; j<=endCol;j++){  // j for column
                System.out.print(matrix[startRow][j]+" ");
            }

            //right
            for(int i=startRow+1; i<=endRow;i++){  // i for row
                System.out.print(matrix[i][endCol]+" "); // print the last element of the row , end col is fixed
            }

            //bottom
            for(int j=endCol-1; j>=startCol;j--){
                if(startRow == endRow){   // if we are at the middle of the matrix, we have to print only one element
                    break;
                }
                System.out.print(matrix[endRow][j]+" ");
            }

            //left
            for(int i=endRow-1;i>=startRow+1;i--){
                if(startCol == endCol){ // so that left does not get printed to right 
                    break;
                }
                System.out.print(matrix[i][startCol]+" ");
            }

            startRow++;
            startCol++;
            endRow--;
            endCol--;
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        int [][] matrix = {
            {1,2,3,4},
            {5,6,7,8},
            {9,10,11,12},
            {13,14,15,16}
        };

        System.out.println("spiral matrix:");
        printSpiralMatrix(matrix);
    }
}
